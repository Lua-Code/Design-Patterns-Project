package facade;

import command.AddDonationCommand;
import command.DeleteDonationCommand;
import command.DonationCommand;
import command.UpdateDonationCommand;
import decorator.BasicReceipt;
import decorator.Receipt;
import decorator.TaxInfoDecorator;
import decorator.ThankYouDecorator;
import model.Donation;
import model.Donor;
import observer.EmailNotificationListener;
import observer.EventManager;
import observer.LogNotificationListener;
import proxy.DonationProtectionProxy;
import proxy.DonationService;
import proxy.UserRole;
import repository.DonationRepository;
import repository.DonorRepository;
import strategy.CheckDonation;
import strategy.DonationProcessor;
import strategy.DonationStrategy;
import strategy.InKindDonation;
import strategy.OnlineDonation;

import java.util.ArrayList;

/**
 * Facade Pattern
 *
 * Single entry point to the donation subsystem. Registering a donation
 * involves several cooperating parts:
 *   - Strategy  : validate and process the payment method
 *   - Command   : persist the add / update / delete operation
 *   - Observer  : notify the donor and the log
 *   - Template Method : receipt layout (header, body, optional section, footer)
 *   - Decorator : thank-you note and optional tax information around that receipt
 *   - Proxy     : protection proxy that only lets admins update or delete donations
 *   - Repositories : MongoDB access
 *
 * Clients such as DonationController only talk to this class, so they
 * no longer depend on, or need to know the order of, those subsystems.
 */
public class DonationFacade {

    private static final String DONATION_EVENT = "donation";

    private final DonorRepository donorRepository;
    private final DonationService donationRepository;

    public DonationFacade() {
        // Proxy Pattern: all donation access goes through the protection proxy.
        // Change to UserRole.STAFF to see update/delete get blocked.
        this(
                new DonorRepository(),
                new DonationProtectionProxy(new DonationRepository(), UserRole.ADMIN)
        );
    }

    public DonationFacade(DonorRepository donorRepository, DonationService donationRepository) {
        this.donorRepository = donorRepository;
        this.donationRepository = donationRepository;
    }

    // ---------- Queries ----------

    public ArrayList<Donor> getDonors() {
        return donorRepository.getAllDonors();
    }

    public ArrayList<Donation> getDonations() {
        return donationRepository.getAllDonations();
    }

    public double getTotalDonations() {
        return donationRepository.getTotalDonations();
    }

    public Donor findDonor(int donorId) {
        return donorRepository.findDonorById(donorId);
    }

    public Donation findDonation(int donationId) {
        return donationRepository.findDonationById(donationId);
    }

    // ---------- Operations ----------

    /**
     * Processes the payment, saves the donation, notifies listeners
     * and builds the receipt in one call.
     *
     * @param draft donation details entered by the user; its id is ignored
     *              because the repository assigns the real id when saving
     * @return the saved donation together with its receipt text
     * @throws IllegalArgumentException if the payment details are rejected
     */
    public DonationResult registerDonation(Donation draft) {

        processPayment(draft);

        DonationCommand<Donation> command = new AddDonationCommand(
                donationRepository,
                draft.getDonor(),
                draft.getAmount(),
                draft.getDonationType(),
                draft.getDonationMethod(),
                draft.getItemName(),
                draft.getQuantity(),
                draft.getPaymentEmail(),
                draft.getPaymentReference(),
                draft.getBankName(),
                draft.getCheckNumber(),
                draft.getAccountHolder(),
                draft.isTaxInfoSelected()
        );

        Donation savedDonation = command.execute();

        notifyDonationRegistered(savedDonation);

        return new DonationResult(savedDonation, buildReceipt(savedDonation));
    }

    /**
     * Re-validates the payment details of an edited donation and saves it.
     *
     * @throws IllegalArgumentException if the payment details are rejected
     * @throws IllegalStateException    if the donation could not be saved
     */
    public void updateDonation(Donation donation) {

        processPayment(donation);

        DonationCommand<Boolean> command = new UpdateDonationCommand(donationRepository, donation);

        if (!command.execute()) {
            throw new IllegalStateException("Could not update donation.");
        }
    }

    /**
     * Deletes the donation with the given id.
     *
     * @throws IllegalArgumentException if no donation has that id
     * @throws IllegalStateException    if the donation could not be deleted
     */
    public void deleteDonation(int donationId) {

        if (findDonation(donationId) == null) {
            throw new IllegalArgumentException("Donation could not be found.");
        }

        DonationCommand<Boolean> command = new DeleteDonationCommand(donationRepository, donationId);

        if (!command.execute()) {
            throw new IllegalStateException("Could not delete donation.");
        }
    }

    // ---------- Subsystem coordination (hidden from clients) ----------

    // Strategy Pattern
    private void processPayment(Donation donation) {

        DonationProcessor processor = new DonationProcessor(createStrategy(donation));

        if (!processor.processDonation(donation.getAmount())) {
            throw new IllegalArgumentException("Donation could not be accepted.");
        }
    }

    private DonationStrategy createStrategy(Donation donation) {

        String method = donation.getDonationMethod();

        if (method == null) {
            throw new IllegalArgumentException("Invalid donation method.");
        }

        switch (method) {
            case "Online":
                return new OnlineDonation(
                        donation.getPaymentEmail(),
                        donation.getPaymentReference()
                );

            case "Check":
                return new CheckDonation(
                        donation.getBankName(),
                        donation.getCheckNumber(),
                        donation.getAccountHolder()
                );

            case "In-Kind":
                return new InKindDonation(donation.getItemName(), donation.getQuantity());

            default:
                throw new IllegalArgumentException("Invalid donation method.");
        }
    }

    // Observer Pattern
    private void notifyDonationRegistered(Donation donation) {

        Donor donor = donation.getDonor();

        EventManager manager = new EventManager(DONATION_EVENT);

        manager.subscribe(DONATION_EVENT, new EmailNotificationListener(donor.getEmail()));
        manager.subscribe(DONATION_EVENT, new LogNotificationListener("DonationLog"));

        String description = donation.getDonationMethod().equals("In-Kind")
                ? donor.getName() + " donated " + donation.getQuantity() + " x " + donation.getItemName() + "."
                : donor.getName() + " donated " + donation.getAmount() + " EGP.";

        try {
            manager.notify(DONATION_EVENT, description);

        } catch (RuntimeException notificationError) {
            // The donation is already saved, so a notification failure must not undo it
            System.err.println("Donation saved, but notification failed: " + notificationError.getMessage());
        }
    }

    // Decorator Pattern
    private String buildReceipt(Donation donation) {

        Receipt receipt = new BasicReceipt(donation);

        receipt = new ThankYouDecorator(receipt, donation.getDonor().getName());

        if (donation.isTaxInfoSelected()) {
            receipt = new TaxInfoDecorator(receipt);
        }

        return receipt.generateReceipt();
    }
}

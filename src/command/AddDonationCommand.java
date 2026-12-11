package command;

import model.Donor;
import model.Donation;
import repository.DonationRepository;

public class AddDonationCommand implements DonationCommand<Donation> {

    private final DonationRepository repository;
    private final Donor donor;
    private final double amount;
    private final String type;
    private final String method;
    private final String itemName;
    private final int quantity;
    private final String paymentEmail;
    private final String paymentReference;
    private final String bankName;
    private final String checkNumber;
    private final String accountHolder;
    private final boolean taxInfoSelected;

    public AddDonationCommand(
            DonationRepository repository,
            Donor donor,
            double amount,
            String type,
            String method,
            String itemName,
            int quantity,
            String paymentEmail,
            String paymentReference,
            String bankName,
            String checkNumber,
            String accountHolder,
            boolean taxInfoSelected) {

        this.repository = repository;
        this.donor = donor;
        this.amount = amount;
        this.type = type;
        this.method = method;
        this.itemName = itemName;
        this.quantity = quantity;
        this.paymentEmail = paymentEmail;
        this.paymentReference = paymentReference;
        this.bankName = bankName;
        this.checkNumber = checkNumber;
        this.accountHolder = accountHolder;
        this.taxInfoSelected = taxInfoSelected;
    }

    @Override
    public Donation execute() {
        return repository.addDonation(
                donor,
                amount,
                type,
                method,
                itemName,
                quantity,
                paymentEmail,
                paymentReference,
                bankName,
                checkNumber,
                accountHolder,
                taxInfoSelected
        );
    }
}
package command;

import repository.DonationRepository;

public class DeleteDonationCommand implements DonationCommand<Boolean> {

    private final DonationRepository repository;
    private final int donationId;

    public DeleteDonationCommand(DonationRepository repository, int donationId) {
        this.repository = repository;
        this.donationId = donationId;
    }

    @Override
    public Boolean execute() {
        return repository.deleteDonation(donationId);
    }
}
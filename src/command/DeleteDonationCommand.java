package command;

import proxy.DonationService;

public class DeleteDonationCommand implements DonationCommand<Boolean> {

    private final DonationService repository;
    private final int donationId;

    public DeleteDonationCommand(DonationService repository, int donationId) {
        this.repository = repository;
        this.donationId = donationId;
    }

    @Override
    public Boolean execute() {
        return repository.deleteDonation(donationId);
    }
}
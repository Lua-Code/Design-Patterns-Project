package command;

import model.Donation;
import proxy.DonationService;

public class UpdateDonationCommand implements DonationCommand<Boolean> {

    private final DonationService repository;
    private final Donation donation;

    public UpdateDonationCommand(DonationService repository, Donation donation) {
        this.repository = repository;
        this.donation = donation;
    }

    @Override
    public Boolean execute() {
        return repository.updateDonation(donation);
    }
}
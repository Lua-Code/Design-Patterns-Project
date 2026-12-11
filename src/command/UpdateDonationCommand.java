package command;

import model.Donation;
import repository.DonationRepository;

public class UpdateDonationCommand implements DonationCommand<Boolean> {

    private final DonationRepository repository;
    private final Donation donation;

    public UpdateDonationCommand(DonationRepository repository, Donation donation) {
        this.repository = repository;
        this.donation = donation;
    }

    @Override
    public Boolean execute() {
        return repository.updateDonation(donation);
    }
}
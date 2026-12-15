package template;

import model.Donation;

/**
 * Shared donation-receipt steps. The contribution lines stay with the subclass
 * because money and in-kind donations are not described the same way.
 */
public abstract class DonationReceipt extends OfficialDocument {

    protected final Donation donation;

    protected DonationReceipt(Donation donation) {

        if (donation == null || donation.getDonor() == null) {
            throw new IllegalArgumentException("A donation receipt needs a donation and a donor.");
        }

        this.donation = donation;
    }

    @Override
    protected String documentTitle() {
        return "DONATION RECEIPT";
    }

    @Override
    protected String renderBody() {

        return "Donation ID: " + donation.getDonationId() + "\n"
                + "Donor: " + donation.getDonor().getName() + "\n"
                + "Donation Type: " + donation.getDonationType() + "\n"
                + "Donation Method: " + donation.getDonationMethod() + "\n"
                + renderContribution();
    }

    protected abstract String renderContribution();
}

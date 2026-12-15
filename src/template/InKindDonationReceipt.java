package template;

import model.Donation;

/**
 * In-kind donations describe an item instead of a payment, so they keep the
 * default hook and do not add a payment section.
 */
public class InKindDonationReceipt extends DonationReceipt {

    public InKindDonationReceipt(Donation donation) {
        super(donation);
    }

    @Override
    protected String renderContribution() {

        return "Item: " + donation.getItemName() + "\n"
                + "Quantity: " + donation.getQuantity() + "\n"
                + "Estimated Value: " + donation.getAmount() + " EGP\n";
    }
}

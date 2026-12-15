package template;

import model.Donation;

/**
 * Online and check donations. The extra section records how the money was paid.
 */
public class MonetaryDonationReceipt extends DonationReceipt {

    public MonetaryDonationReceipt(Donation donation) {
        super(donation);
    }

    @Override
    protected String renderContribution() {
        return "Amount: " + donation.getAmount() + " EGP\n";
    }

    @Override
    protected boolean includeExtraSection() {
        return true;
    }

    @Override
    protected String renderExtraSection() {

        if ("Check".equalsIgnoreCase(donation.getDonationMethod())) {

            return "Bank: " + donation.getBankName() + "\n"
                    + "Check Number: " + donation.getCheckNumber() + "\n"
                    + "Account Holder: " + donation.getAccountHolder() + "\n";
        }

        return "Payment Email: " + donation.getPaymentEmail() + "\n"
                + "Payment Reference: " + donation.getPaymentReference() + "\n";
    }
}

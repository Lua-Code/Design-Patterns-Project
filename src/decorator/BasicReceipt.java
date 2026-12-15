package decorator;

import model.Donation;
import template.DonationReceipt;
import template.InKindDonationReceipt;
import template.MonetaryDonationReceipt;

public class BasicReceipt implements Receipt {

    private Donation donation;

    public BasicReceipt(Donation donation) {
        this.donation = donation;
    }

    @Override
    public String generateReceipt() {

        // Template Method: the receipt layout is fixed; the contribution lines vary
        DonationReceipt document = donation.getDonationMethod().equalsIgnoreCase("In-Kind")
                ? new InKindDonationReceipt(donation)
                : new MonetaryDonationReceipt(donation);

        return document.generate();
    }

}

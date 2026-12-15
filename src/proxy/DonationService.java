package proxy;

import model.Donation;
import model.Donor;

import java.util.ArrayList;

public interface DonationService {

    Donation addDonation(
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
            boolean taxInfoSelected);

    ArrayList<Donation> getAllDonations();

    Donation findDonationById(int donationId);

    ArrayList<Donation> findDonationsByDonorId(int donorId);

    boolean updateDonation(Donation donation);

    boolean deleteDonation(int donationId);

    double getTotalDonations();
}

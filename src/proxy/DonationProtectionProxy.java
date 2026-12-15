package proxy;

import model.Donation;
import model.Donor;

import java.util.ArrayList;

public class DonationProtectionProxy implements DonationService {

    private final DonationService realService;
    private final UserRole currentRole;

    public DonationProtectionProxy(DonationService realService, UserRole currentRole) {
        this.realService = realService;
        this.currentRole = currentRole;
    }

    @Override
    public Donation addDonation(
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

        return realService.addDonation(
                donor, amount, type, method, itemName, quantity,
                paymentEmail, paymentReference, bankName,
                checkNumber, accountHolder, taxInfoSelected
        );
    }

    @Override
    public ArrayList<Donation> getAllDonations() {
        return realService.getAllDonations();
    }

    @Override
    public Donation findDonationById(int donationId) {
        return realService.findDonationById(donationId);
    }

    @Override
    public ArrayList<Donation> findDonationsByDonorId(int donorId) {
        return realService.findDonationsByDonorId(donorId);
    }

    @Override
    public boolean updateDonation(Donation donation) {
        requireAdmin("update");
        return realService.updateDonation(donation);
    }

    @Override
    public boolean deleteDonation(int donationId) {
        requireAdmin("delete");
        return realService.deleteDonation(donationId);
    }

    @Override
    public double getTotalDonations() {
        return realService.getTotalDonations();
    }

    public UserRole getCurrentRole() {
        return currentRole;
    }

    private void requireAdmin(String action) {
        if (currentRole != UserRole.ADMIN) {
            System.out.println("Access denied: " + currentRole + " tried to " + action + " a donation.");
            throw new SecurityException("Only an admin can " + action + " donations.");
        }
    }
}

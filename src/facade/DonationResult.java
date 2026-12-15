package facade;

import model.Donation;

/**
 * Outcome of a donation registered through {@link DonationFacade}:
 * the saved donation and its fully decorated receipt text.
 */
public record DonationResult(Donation donation, String receipt) {
}

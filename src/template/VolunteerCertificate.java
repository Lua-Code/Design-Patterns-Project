package template;

import model.Volunteer;

/**
 * Volunteer certificate. The recognition paragraph is optional and appears
 * only after the volunteer has recorded enough hours.
 */
public class VolunteerCertificate extends OfficialDocument {

    private static final double RECOGNITION_HOURS = 10;

    private final Volunteer volunteer;

    public VolunteerCertificate(Volunteer volunteer) {

        if (volunteer == null) {
            throw new IllegalArgumentException("A certificate needs a volunteer.");
        }

        this.volunteer = volunteer;
    }

    @Override
    protected String documentTitle() {
        return "VOLUNTEER CERTIFICATE";
    }

    @Override
    protected String renderBody() {

        return "Volunteer ID: " + volunteer.getId() + "\n"
                + "Name: " + volunteer.getName() + "\n"
                + "Email: " + volunteer.getEmail() + "\n"
                + "Phone: " + volunteer.getPhone() + "\n"
                + "Skills: " + formatSkills() + "\n"
                + "Availability: " + volunteer.getAvailability() + "\n"
                + "Volunteer Hours: " + volunteer.getVolunteerHours() + "\n";
    }

    @Override
    protected boolean includeExtraSection() {
        return volunteer.getVolunteerHours() >= RECOGNITION_HOURS;
    }

    @Override
    protected String renderExtraSection() {

        return "Recognition: " + volunteer.getName()
                + " has contributed " + volunteer.getVolunteerHours()
                + " hours of service.\n";
    }

    @Override
    protected String renderFooter() {

        return super.renderFooter()
                + "Authorized signature: _______________________\n";
    }

    private String formatSkills() {

        if (volunteer.getSkills().isEmpty()) {
            return "None";
        }

        return String.join(", ", volunteer.getSkills());
    }
}

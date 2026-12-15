package template;

import singleton.OrganizationManager;

import java.time.LocalDate;

/**
 * Template Method Pattern
 *
 * generate() is the fixed skeleton for every official document:
 *   1. header, including the organization identity and the document title
 *   2. body, supplied by the subclass
 *   3. an optional extra section, included only when the subclass asks for it
 *   4. footer
 *
 * Subclasses fill in the steps that change. They do not change the order.
 */
public abstract class OfficialDocument {

    public final String generate() {

        StringBuilder document = new StringBuilder();

        document.append(renderHeader());
        document.append(renderBody());

        if (includeExtraSection()) {
            document.append(renderExtraSection());
        }

        document.append(renderFooter());

        return document.toString();
    }

    protected String renderHeader() {

        OrganizationManager organization = OrganizationManager.getInstance();

        return organization.getOrganizationName() + "\n"
                + organization.getOrganizationEmail()
                + " | "
                + organization.getOrganizationPhone() + "\n"
                + "================================\n"
                + documentTitle() + "\n"
                + "================================\n";
    }

    protected abstract String documentTitle();

    protected abstract String renderBody();

    /**
     * Hook. The skeleton skips the extra section unless a subclass opts in.
     */
    protected boolean includeExtraSection() {
        return false;
    }

    protected String renderExtraSection() {
        return "";
    }

    protected String renderFooter() {
        return "--------------------------------\n"
                + "Date: " + LocalDate.now() + "\n";
    }
}

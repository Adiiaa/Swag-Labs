package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutPage {
    private Page page;

    private final Locator firstNameField;
    private final Locator lastNameField;
    private final Locator postalCodeField;
    private final Locator continueButton;
    private final Locator finishButton;
    private final Locator successMessage;

    public CheckoutPage(Page page) {
        this.page = page;

        this.firstNameField = page.locator("#first-name");
        this.lastNameField = page.locator("#last-name");
        this.postalCodeField = page.locator("#postal-code");
        this.continueButton = page.locator("#continue");
        this.finishButton = page.locator("#finish");
        this.successMessage = page.locator("text=Thank you");
    }

    public void fillInformation(String first, String last, String zip) {
        firstNameField.fill(first);
        lastNameField.fill(last);
        postalCodeField.fill(zip);
    }

    public void continueCheckout() {
        continueButton.click();
    }

    public void finishCheckout() {
        finishButton.click();
    }

    public boolean isSuccessMessageVisible() {
        return successMessage.isVisible();
    }
}

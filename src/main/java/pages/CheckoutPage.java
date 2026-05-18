package pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {
    private Page page;

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public void fillInformation(String first, String last, String zip) {
        page.fill("#first-name", first);
        page.fill("#last-name", last);
        page.fill("#postal-code", zip);
    }

    public void continueCheckout() {
        page.click("#continue");
    }

    public void finishCheckout() {
        page.click("#finish");
    }

    public boolean isSuccessMessageVisible() {
        return page.locator("text=Thank you").isVisible();
    }
}

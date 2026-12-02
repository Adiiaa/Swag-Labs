package flow;

import com.microsoft.playwright.Page;
import pages.CartPage;
import pages.CheckoutPage;

public class CheckoutFlow {

    private CartFlow cartFlow;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    public CheckoutFlow(Page page) {

        cartFlow = new CartFlow(page);

        cartPage = new CartPage(page);
        checkoutPage = new CheckoutPage(page);
    }

    public void completeCheckout() {

        cartFlow.addProductToCart();

        cartPage.clickCheckout();

        checkoutPage.fillInformation(
                "John",
                "Doe",
                "0000"
        );

        checkoutPage.continueCheckout();
        checkoutPage.finishCheckout();
    }

    public boolean isCheckoutSuccessful() {
        return checkoutPage.isSuccessMessageVisible();
    }
}

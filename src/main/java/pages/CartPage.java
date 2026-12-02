package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {
    private Page page;

    private final Locator checkoutButton;
    private final Locator cartItems;

    public CartPage(Page page){
        this.page = page;
        this.checkoutButton = page.locator("#checkout");
        this.cartItems = page.locator(".cart_item");
    }

    public void clickCheckout() {
        checkoutButton.click();
    }

    public int getCartItemCount() {
        return cartItems.count();
    }
}

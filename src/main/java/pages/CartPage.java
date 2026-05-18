package pages;

import com.microsoft.playwright.Page;

public class CartPage {
    private Page page;

    public CartPage(Page page){
        this.page = page;
    }

    public void clickCheckout() {
        page.click("#checkout");
    }

    public int getCartItemCount() {
        return page.locator(".cart_item").count();
    }
}

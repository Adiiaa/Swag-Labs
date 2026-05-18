package flow;

import com.microsoft.playwright.Page;
import pages.CartPage;
import pages.ProductPage;

public class CartFlow {

    private ProductPage productPage;
    private CartPage cartPage;
    private LoginFlow loginFlow;

    public CartFlow(Page page) {

        productPage = new ProductPage(page);
        cartPage = new CartPage(page);

        loginFlow = new LoginFlow(page);
    }

    public void addProductToCart() {

        loginFlow.loginAsStandardUser();

        productPage.addFirstItemToCart();

        productPage.openCart();
    }

    public boolean isProductAddedToCart() {
        return cartPage.getCartItemCount() > 0;
    }
}

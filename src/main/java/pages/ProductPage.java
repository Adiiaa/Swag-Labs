package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class ProductPage {
    private Page page;

    private final Locator inventoryButtons;
    private final Locator cartLink;
    private final Locator sortDropdown;
    private final Locator productNames;
    private final Locator productPrices;

    public ProductPage(Page page){
        this.page= page;

        this.inventoryButtons = page.locator(".inventory_item button");
        this.cartLink = page.locator(".shopping_cart_link");
        this.sortDropdown = page.locator(".product_sort_container");
        this.productNames = page.locator(".inventory_item_name");
        this.productPrices = page.locator(".inventory_item_price");
    }

    public void addFirstItemToCart() {
        inventoryButtons.first().click();
    }

    public void openCart() {
        cartLink.click();
    }
    public void sortProducts(String option) {
        sortDropdown.selectOption(option);
    }
    public List<String> getProductNames() {
        return productNames.allTextContents();
    }
    public List<String> getProductPrices() {
        return productPrices.allTextContents();
    }
    public List<Double> getPricesAsNumbers() {
        return productPrices
                .allTextContents()
                .stream()
                .map(price ->
                        Double.parseDouble(
                                price.replace("$", "")
                        )
                )
                .toList();
    }
}

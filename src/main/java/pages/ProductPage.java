package pages;

import com.microsoft.playwright.Page;

import java.util.List;

public class ProductPage {
    private Page page;

    public ProductPage(Page page){
        this.page= page;
    }

    public void addFirstItemToCart() {
        page.locator(".inventory_item button").first().click();
    }

    public void openCart() {
        page.click(".shopping_cart_link");
    }
    public void sortProducts(String option) {
        page.locator(".product_sort_container").selectOption(option);
    }
    public List<String> getProductNames() {
        return page.locator(".inventory_item_name").allTextContents();
    }
    public List<String> getProductPrices() {
        return page.locator(".inventory_item_price").allTextContents();
    }
    public List<Double> getPricesAsNumbers() {

        return page.locator(".inventory_item_price")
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

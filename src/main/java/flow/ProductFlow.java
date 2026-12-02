package flow;

import com.microsoft.playwright.Page;
import pages.ProductPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductFlow {

    private ProductPage productPage;
    private LoginFlow loginFlow;

    public ProductFlow(Page page) {

        productPage = new ProductPage(page);
        loginFlow = new LoginFlow(page);
    }

    public void sortAToZ() {

        loginFlow.loginAsStandardUser();

        productPage.sortProducts("az");
    }

    public boolean isSortedAToZ() {

        List<String> actualNames =
                productPage.getProductNames();

        List<String> expectedNames =
                new ArrayList<>(actualNames);

        Collections.sort(expectedNames);

        return expectedNames.equals(actualNames);
    }
    public void sortZToA() {

        loginFlow.loginAsStandardUser();

        productPage.sortProducts("za");
    }

    public boolean isSortedZToA() {

        List<String> actualNames =
                productPage.getProductNames();

        List<String> expectedNames =
                new ArrayList<>(actualNames);

        expectedNames.sort(Collections.reverseOrder());

        return expectedNames.equals(actualNames);
    }

    public void sortLowToHigh() {

        loginFlow.loginAsStandardUser();

        productPage.sortProducts("lohi");
    }

    public boolean isSortedLowToHigh() {

        List<Double> actualPrices =
                productPage.getPricesAsNumbers();

        List<Double> expectedPrices =
                new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        return expectedPrices.equals(actualPrices);
    }

    public void sortHighToLow() {

        loginFlow.loginAsStandardUser();

        productPage.sortProducts("hilo");
    }

    public boolean isSortedHighToLow() {

        List<Double> actualPrices =
                productPage.getPricesAsNumbers();

        List<Double> expectedPrices =
                new ArrayList<>(actualPrices);

        expectedPrices.sort(Collections.reverseOrder());

        return expectedPrices.equals(actualPrices);
    }
}

package ProductFunctionality;

import Base.BaseTest;
import flow.ProductFlow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProductTest extends BaseTest {

    @Test
    void testSortAToZ() {

        ProductFlow productFlow = new ProductFlow(page);

        productFlow.sortAToZ();

        Assertions.assertTrue(
                productFlow.isSortedAToZ()
        );
    }

    @Test
    void testSortZToA() {

        ProductFlow productFlow = new ProductFlow(page);

        productFlow.sortZToA();

        Assertions.assertTrue(
                productFlow.isSortedZToA()
        );
    }

    @Test
    void testSortLowToHigh() {

        ProductFlow productFlow = new ProductFlow(page);

        productFlow.sortLowToHigh();

        Assertions.assertTrue(
                productFlow.isSortedLowToHigh()
        );
    }

    @Test
    void testSortHighToLow() {

        ProductFlow productFlow = new ProductFlow(page);

        productFlow.sortHighToLow();

        Assertions.assertTrue(
                productFlow.isSortedHighToLow()
        );
    }
}

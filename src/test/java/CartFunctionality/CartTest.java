package CartFunctionality;

import Base.BaseTest;
import flow.CartFlow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class CartTest extends BaseTest {

    @Test
    void testCart() {

        CartFlow cartFlow = new CartFlow(page);

        cartFlow.addProductToCart();

        Assertions.assertTrue(
                cartFlow.isProductAddedToCart()
        );
    }
}

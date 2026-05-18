package CheckoutFlow;

import Base.BaseTest;
import flow.CheckoutFlow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class CheckoutTest extends BaseTest {


    @Test
    void testCheckout() {

        CheckoutFlow checkoutFlow = new CheckoutFlow(page);

        checkoutFlow.completeCheckout();

        Assertions.assertTrue(
                checkoutFlow.isCheckoutSuccessful()
        );
    }
}

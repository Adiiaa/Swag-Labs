package Authentication;

import Base.BaseTest;
import flow.LoginFlow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class LoginTest extends BaseTest {
    @Test
    void testLogin() {

        LoginFlow loginFlow = new LoginFlow(page);

        loginFlow.loginAsStandardUser();

        Assertions.assertTrue(
                loginFlow.isLoginSuccessful()
        );
    }

}

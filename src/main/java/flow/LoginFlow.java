package flow;

import com.microsoft.playwright.Page;
import pages.LoginPage;

public class LoginFlow {

    private LoginPage loginPage;
    private Page page;

    public LoginFlow(Page page) {
        this.page = page;
        loginPage = new LoginPage(page);
    }

    public void loginAsStandardUser() {

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );
    }

    public boolean isLoginSuccessful() {
        return page.url().contains("inventory");
    }
}

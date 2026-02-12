package procedures;

import org.testng.Reporter;
import pages.LoginPage;
import utils.WaitUtils;

public class LoginProcedure {

    private LoginPage loginPage;

    public LoginProcedure(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    public void login(String user, String pass) {

        Reporter.log("STEP 1: Open login modal");
        loginPage.openLogin();
        WaitUtils.sleep(2000);

        Reporter.log("STEP 2: Enter username");
        Reporter.log("STEP 3: Enter password");
        loginPage.login(user, pass);
        WaitUtils.sleep(3000);

        Reporter.log("STEP 4: Login completed successfully");
        WaitUtils.sleep(1000);
    }
}

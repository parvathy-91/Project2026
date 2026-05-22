
    package Tests;

import Hooks.Hook;
import PageObjects.LoginPage;
import Utils.CredentialsStorage;

import org.testng.Assert;
import org.testng.annotations.Test;

    public class LoginPage_Test extends Hook {

        @Test(priority = 2)
        public void login_test() {

            // Get stored credentials
            String email = CredentialsStorage.getRegisteredEmail();
            String password = CredentialsStorage.getRegisteredPassword();

            logger.info("Retrieved Email: " + email);
            logger.info("Retrieved Password: " + password);

            LoginPage loginPage = new LoginPage(driver);

            try {

                logger.info("STEP 1: Closing popup");
                loginPage.clickCloseButton();

                logger.info("STEP 2: Clicking Explore");
                loginPage.clickExploreButton();

                logger.info("STEP 3: Logging in");

                loginPage.login(email, password);

                logger.info("STEP 4: Validating login");

                boolean status = loginPage.isLoginSuccessful();

                Assert.assertTrue(status, "Login failed");

                logger.info("Login successful");

            } catch (Exception e) {

                logger.error("Login test failed", e);
                Assert.fail("Login failed: " + e.getMessage());
            }
        }
    }


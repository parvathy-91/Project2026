
    package Tests;

import Hooks.Hook;
import PageObjects.ProfileCompletionPage;

import Utils.CredentialsUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

    public class ProfileCompletionPage_Test extends Hook {

        @Test(priority = 2)
        public void complete_profile_test() {

            // Get stored credentials
            String email = CredentialsUtil.getEmail();
            String password = CredentialsUtil.getPassword();
            logger.info("Retrieved Email: " + email);
            logger.info("Retrieved Password: " + password);

            ProfileCompletionPage profilePage  = new ProfileCompletionPage(driver);



                logger.info("STEP 1: Closing popup");
                profilePage.clickCloseButton();

                logger.info("STEP 2: Clicking Explore");
                profilePage.clickExploreButton();

                logger.info("STEP 3: Logging in");

                profilePage.login(email, password);

                logger.info("STEP 4: Validating login");

                boolean status = profilePage.isLoginSuccessful();

                Assert.assertTrue(status, "Login failed");


            }
            }




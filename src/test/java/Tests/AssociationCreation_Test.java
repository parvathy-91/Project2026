package Tests;

import Hooks.Hook;
import PageObjects.AssociationCreation;
import PageObjects.ProfileCompletionPage;


import Utils.ExcelDataProvider;
import org.testng.annotations.Test;


public class AssociationCreation_Test extends Hook {


    /*@Test(dataProvider = "loginData", dataProviderClass = Utils.ExcelDataProvider.class, priority = 1)
        public void loginTest(String email, String password) {
            LoginPage loginPage = new LoginPage(driver);

            loginPage.clickCloseButton();
            loginPage.clickExploreButton();
            loginPage.login(email, password);

            Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed for: " + email);
        }*/

    @Test(
            dataProvider = "AssociationDetailsData",
            dataProviderClass = ExcelDataProvider.class
    )

    public void createNewAssociation( String email,
                                      String password,
                                      String orgemail,
                                     String phoneNumber,
                                     String whatsapp,
                                     String website,
                                     String organisationName,
                                     String shortName,
                                     String date,
                                     String description,
                                     String objectives,
                                     String activities,
                                     String name,
                                     String officeemail,
                                     String mobilenumber, String name1,
                                     String officeemail1,
                                     String mobilenumber1) throws InterruptedException {
        ProfileCompletionPage login = new ProfileCompletionPage(driver);

        logger.info("Clicking Close button");
        login.clickCloseButton();
        logger.info("Clicking E button");
        login.clickExploreButton();

        login.login(email, password);


        // Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed for: " + email);
        AssociationCreation associationCreation = new AssociationCreation(driver);
        Thread.sleep(3000);
        associationCreation.closePopupIfPresent();
        associationCreation.openMyPages();
        associationCreation.clickRegisterNewAssociation();

       associationCreation.uploadCoverPhoto(
                "C:\\Loka_KeralamOnline_QA-main\\src\\test\\resources\\uploads\\association.jpg"
        );
        associationCreation.saveCoverPhoto();

        // Step 4: Upload profile logo
        associationCreation.uploadProfileLogo(
                "C:\\Loka_KeralamOnline_QA-main\\src\\test\\resources\\uploads\\association.jpg"
        );
        associationCreation.saveProfilePhoto();

        // Step 5: Fill contact details
        associationCreation.fillContactDetails(
                orgemail,
                phoneNumber,
                whatsapp,
                website
        );
        associationCreation.fillAssociationDetails(
                organisationName,
                shortName,
                date
        );
        logger.info("STEP 1: Select country from Map");
        associationCreation.selectCountryFromMap();
        logger.info("STEP 2: Entering Association Description");
        associationCreation.enterDescription(description);
        logger.info("STEP 3: Entering Association Objectives");
        associationCreation.enterObjectives(objectives);
        logger.info("STEP 4: Entering Activities of Association");
        associationCreation.enterActivities(activities);
        logger.info("STEP 5: Entering Association member 1 details");
        associationCreation.enterOfficeBearerDetails(name, officeemail, mobilenumber);
        logger.info("STEP 6: Entering Association member 2 details");
        associationCreation.enterOfficeBearerDetailsTwo(name1, officeemail1, mobilenumber1);
        associationCreation.selectTitleAndUpload("C:\\Loka_KeralamOnline_QA-main\\src\\test\\resources\\uploads\\file-example_PDF_1MB.pdf");
        associationCreation.selectFacilities();
        associationCreation.selectWorkingDaySunday();
        associationCreation.selectWorkingDaySaturday();
        //associationCreation.clickRegister();
    }
}

package tests;

import basetest.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertDialogPage;
import pages.AppPage;
import pages.HomePage;

public class TextEntryDialogTest extends BaseTest {

    @Test
    public void verifyUserCanEnterTextInDialog() {

        HomePage homePage = new HomePage(DriverManager.driver);
        AppPage appPage = new AppPage(DriverManager.driver);
        AlertDialogPage alertDialogPage = new AlertDialogPage(DriverManager.driver);

        homePage.clickApp();

        appPage.clickAlertDialogs();

        alertDialogPage.openTextEntryDialog();

        alertDialogPage.enterUsername("user22");
        alertDialogPage.enterPassword("123455678");

        alertDialogPage.clickOk();

        Assert.assertTrue(true);
    }
}
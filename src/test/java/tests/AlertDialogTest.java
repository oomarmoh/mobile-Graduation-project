package tests;

import basetest.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertDialogPage;
import pages.AppPage;
import pages.HomePage;

public class AlertDialogTest extends BaseTest {

    @Test
    public void verifyAlertDialogAppears() {

        HomePage homePage = new HomePage(DriverManager.driver);
        AppPage appPage = new AppPage(DriverManager.driver);
        AlertDialogPage alertDialogPage = new AlertDialogPage(DriverManager.driver);

        homePage.clickApp();

        appPage.clickAlertDialogs();

        alertDialogPage.openOkCancelDialog();

        Assert.assertTrue(alertDialogPage.isDialogDisplayed());

        alertDialogPage.clickOk();
    }
}
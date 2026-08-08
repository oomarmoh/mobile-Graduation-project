package tests;

import basetest.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccessibilityPage;
import pages.HomePage;

public class AccessibilityTest extends BaseTest {

    @Test
    public void verifyAccessibilityScreen() {

        HomePage homePage = new HomePage(DriverManager.driver);
        AccessibilityPage accessibilityPage = new AccessibilityPage(DriverManager.driver);

        homePage.clickAccessibility();

        Assert.assertTrue(accessibilityPage.isNodeProviderDisplayed());
    }
}
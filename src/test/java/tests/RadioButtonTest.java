package tests;

import basetest.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ControlsPage;
import pages.ViewsPage;

public class RadioButtonTest extends BaseTest {

    @Test
    public void verifyUserCanSelectRadioButton() {

        ViewsPage viewsPage = new ViewsPage(DriverManager.driver);
        ControlsPage controlsPage = new ControlsPage(DriverManager.driver);

        viewsPage.openControlsPage();

        controlsPage.clickRadioButton();

        Assert.assertTrue(controlsPage.isRadioButtonSelected());
    }
}
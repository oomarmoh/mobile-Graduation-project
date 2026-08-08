package tests;

import basetest.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ControlsPage;
import pages.ViewsPage;

public class CheckBoxTest extends BaseTest {

    @Test
    public void verifyUserCanSelectCheckbox() {

        ViewsPage viewsPage = new ViewsPage(DriverManager.driver);
        ControlsPage controlsPage = new ControlsPage(DriverManager.driver);

        viewsPage.openControlsPage();

        controlsPage.clickCheckBox();

        Assert.assertTrue(controlsPage.isCheckBoxChecked());
    }
}
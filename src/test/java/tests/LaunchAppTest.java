package tests;

import basetest.BaseTest;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LaunchAppTest extends BaseTest {

    @Test
    public void launchApplication() {
        Assert.assertNotNull(DriverManager.driver);
    }
}
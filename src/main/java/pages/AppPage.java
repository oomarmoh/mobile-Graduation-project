package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class AppPage {

    AndroidDriver driver;

    public AppPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private final By alertDialogs =
            AppiumBy.accessibilityId("Alert Dialogs");

    public void clickAlertDialogs() {
        driver.findElement(alertDialogs).click();
    }
}
package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ViewsPage {

    AndroidDriver driver;

    public ViewsPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private final By views =
            AppiumBy.accessibilityId("Views");

    private final By controls =
            AppiumBy.accessibilityId("Controls");

    private final By lightTheme =
            AppiumBy.accessibilityId("1. Light Theme");

    public void openControlsPage() {
        driver.findElement(views).click();
        driver.findElement(controls).click();
        driver.findElement(lightTheme).click();
    }
}
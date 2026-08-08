package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class AccessibilityPage {

    AndroidDriver driver;

    public AccessibilityPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private final By nodeProvider =
            AppiumBy.accessibilityId("Accessibility Node Provider");

    public boolean isNodeProviderDisplayed() {
        return driver.findElement(nodeProvider).isDisplayed();
    }
}
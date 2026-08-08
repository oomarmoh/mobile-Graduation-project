package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage {

    AndroidDriver driver;

    public HomePage(AndroidDriver driver){
        this.driver = driver;
    }

    private final By accessibilityBtn =
            AppiumBy.accessibilityId("Accessibility");

    public void clickAccessibility(){
        driver.findElement(accessibilityBtn).click();
    }
    private final By appMenu = AppiumBy.accessibilityId("App");

    public void clickApp() {
        driver.findElement(appMenu).click();
    }
}
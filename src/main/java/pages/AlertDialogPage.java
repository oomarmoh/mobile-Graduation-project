package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class AlertDialogPage {

    AndroidDriver driver;

    public AlertDialogPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private final By okCancelDialog =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().resourceId(\"io.appium.android.apis:id/two_buttons\")"
            );

    private final By okButton =
            AppiumBy.id("android:id/button1");

    private final By cancelButton =
            AppiumBy.id("android:id/button2");

    public void openOkCancelDialog() {
        driver.findElement(okCancelDialog).click();
    }

    public boolean isDialogDisplayed() {
        return driver.findElement(okButton).isDisplayed()
                && driver.findElement(cancelButton).isDisplayed();
    }

    public void clickOk() {
        driver.findElement(okButton).click();
    }
    private final By textEntryDialog =
            AppiumBy.accessibilityId("Text Entry dialog");

    private final By username =
            AppiumBy.id("io.appium.android.apis:id/username_edit");

    private final By password =
            AppiumBy.id("io.appium.android.apis:id/password_edit");

    public void openTextEntryDialog() {
        driver.findElement(textEntryDialog).click();
    }

    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

}
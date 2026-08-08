package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ControlsPage {

    AndroidDriver driver;

    public ControlsPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private final By checkBox =
            AppiumBy.accessibilityId("Checkbox 1");

    private final By radioButton =
            AppiumBy.accessibilityId("RadioButton 1");

    public void clickCheckBox() {
        driver.findElement(checkBox).click();
    }

    public boolean isCheckBoxChecked() {
        return driver.findElement(checkBox).getAttribute("checked").equals("true");
    }

    public void clickRadioButton() {
        driver.findElement(radioButton).click();
    }

    public boolean isRadioButtonSelected() {
        return driver.findElement(radioButton).getAttribute("checked").equals("true");
    }
}
package pages;

import base.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.WaitUtils;

public class LoginPage {

    private AppiumDriver driver = DriverManager.getDriver();

    // Locators
    private By inputMob = By.id("newland.raya.aman:id/mob_num_login_pos_et");
    private By pinLocator = By.id("newland.raya.aman:id/pass_login_pos_et");
    private By loginButton = By.id("newland.raya.aman:id/login_pos_btn");
    private By assertHomeText = By.id("newland.raya.aman:id/payment_balance_tv");

    // Actions
    public void enterMobileNumber(String mobile) {
        WaitUtils.waitUntilVisible(inputMob).sendKeys(mobile);
    }

    public void enterPIN(String pin) {
        WaitUtils.waitUntilVisible(pinLocator).sendKeys(pin);
    }

    public void tapLogin() {
        WaitUtils.waitUntilClickable(loginButton).click();
    }

    public boolean homeScreenIsDisplayed() {
        return WaitUtils.waitUntilVisible(assertHomeText).isDisplayed();
    }

    public void loginToPOS() {
        enterMobileNumber("01126318139");
        tapLogin();
        enterPIN("1515");
        tapLogin();
        Assert.assertTrue(
                homeScreenIsDisplayed(),
                "Home screen text did not appear after login"
        );
    }
}

package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import utils.ConfigReader;

import java.net.URL;

public class DriverManager {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        return driver;
    }

    public static void initializeDriver() {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            caps.setCapability("platformName", ConfigReader.get("platformName"));
            caps.setCapability("appium:automationName", ConfigReader.get("automationName"));
            caps.setCapability("appium:deviceName", ConfigReader.get("deviceName"));
            caps.setCapability("appium:udid", ConfigReader.get("udid"));
            caps.setCapability("appium:appPackage", ConfigReader.get("appPackage"));
            caps.setCapability("appium:appActivity", ConfigReader.get("appActivity"));

            driver = new AndroidDriver(
                    new URL(ConfigReader.get("appiumServerURL")),
                    caps
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Appium driver", e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}

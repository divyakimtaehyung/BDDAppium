package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;

public class BaseTest {
    protected static AppiumDriver<MobileElement> driver;
    protected static Logger log = LoggerFactory.getLogger(BaseTest.class);

    public void startDriver(String platform) throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();

        if (platform.equalsIgnoreCase("android")) {
            caps.setCapability("platformName", "Android");
            caps.setCapability("deviceName", "Android Emulator");
            caps.setCapability("appPackage", "com.example");
            caps.setCapability("appActivity", ".MainActivity");
            driver = new AndroidDriver<>(new URL("http://localhost:4723/wd/hub"), caps);
        } else {
            caps.setCapability("platformName", "iOS");
            caps.setCapability("deviceName", "iPhone Simulator");
            caps.setCapability("bundleId", "com.example.ios");
            driver = new IOSDriver<>(new URL("http://localhost:4723/wd/hub"), caps);
        }
        log.info("Driver started for " + platform);
    }

    public void quit() {
        if (driver != null) {
            driver.quit();
            log.info("Driver stopped");
        }
    }
}

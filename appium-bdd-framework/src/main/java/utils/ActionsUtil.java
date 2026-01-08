package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;
import io.appium.java_client.touch.TouchAction;
import org.openqa.selenium.OutputType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.time.Duration;

public class ActionsUtil {
    AppiumDriver<MobileElement> driver;
    Logger log = LoggerFactory.getLogger(ActionsUtil.class);

    public ActionsUtil(AppiumDriver<MobileElement> driver) {
        this.driver = driver;
    }

    public void click(MobileElement el) {
        el.click();
        log.info("Clicked element");
    }

    public void tap(MobileElement el) {
        new TouchAction<>(driver).tap(TapOptions.tapOptions()
                .withElement(ElementOption.element(el))).perform();
        log.info("Tapped element");
    }

    public void longPress(MobileElement el) {
        new TouchAction<>(driver).longPress(LongPressOptions.longPressOptions()
                .withElement(ElementOption.element(el))
                .withDuration(Duration.ofSeconds(2))).release().perform();
        log.info("Long pressed element");
    }

    public void dragAndDrop(MobileElement from, MobileElement to) {
        new TouchAction<>(driver)
                .longPress(ElementOption.element(from))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1)))
                .moveTo(ElementOption.element(to))
                .release().perform();
        log.info("Dragged and dropped");
    }

    public void takeScreenshot(String name) {
        File src = driver.getScreenshotAs(OutputType.FILE);
        src.renameTo(new File("screenshots/" + name + ".png"));
        log.info("Screenshot taken");
    }
}

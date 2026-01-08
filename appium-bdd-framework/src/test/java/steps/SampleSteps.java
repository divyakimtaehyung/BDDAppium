package steps;

import base.BaseTest;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;
import io.cucumber.java.en.*;
import utils.ActionsUtil;

public class SampleSteps extends BaseTest {

    ActionsUtil actions;

    @AndroidFindBy(id = "login")
    @iOSXCUITFindBy(id = "login")
    MobileElement loginBtn;

    @Given("app is launched on {string}")
    public void app_launched(String platform) throws Exception {
        startDriver(platform);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        actions = new ActionsUtil(driver);
    }

    @When("user taps login")
    public void tap_login() {
        actions.tap(loginBtn);
    }

    @Then("close app")
    public void close_app() {
        quit();
    }
}

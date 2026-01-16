package step_definitions;

import browser.BrowserManager;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class Loginpage_Steps {
    public BrowserManager browserManager;
    private String alertText;

    public Loginpage_Steps(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }

    @And("I type a username")
    public void i_type_a_username() {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("webdriver");
    }
    @And("I type an incorrect password")
    public void i_type_an_incorrect_password() {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("webdriver12");
    }
    @And("I type a correct password")
    public void i_type_a_correct_password() {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("webdriver123");
    }
    @And("I click on login button")
    public void i_click_on_login_button() {
        browserManager.page.onceDialog(dialog -> {
            alertText = dialog.message();
            dialog.accept();
        });

        Page.WaitForSelectorOptions options = new Page.WaitForSelectorOptions().setTimeout(5000);

        browserManager.page.waitForSelector("button#login-button", options);

        browserManager.page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();

        //browserManager.page.click("button#login-button");
    }
    @Then("I should be presented with a successful login message in an alert box")
    public void i_should_be_presented_with_a_successful_login_message_in_an_alert_box() {
        Assert.assertEquals(alertText, "validation succeeded", "The alert text does not match the expected text!");
    }

    @Then("I should be presented with a unsuccessful login message in an alert box")
    public void i_should_be_presented_with_a_unsuccessful_login_message_in_an_alert_box() {
        Assert.assertEquals(alertText, "validation failed", "The alert text does not match the expected text!");
    }

}

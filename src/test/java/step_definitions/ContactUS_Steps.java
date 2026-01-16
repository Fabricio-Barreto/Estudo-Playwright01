package step_definitions;

import browser.BrowserManager;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.datafaker.Faker;
import org.testng.Assert;

import java.awt.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertTrue;

public class ContactUS_Steps {
    public BrowserManager browserManager;
    private final Faker faker = new Faker();

    public ContactUS_Steps(BrowserManager browserManager) {
        this.browserManager = browserManager;
    }

    @And("I type a first name")
    public void i_type_a_first_name() {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name")).fill("Fabricio");
    }
    @And("I type a last name")
    public void i_type_a_last_name() {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name")).fill("Barreto Nogueira");
    }
    @And("I enter an email address")
    public void i_enter_an_email_address() {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email Address")).fill("email@teste.com");
    }
    @And("I type a comment")
    public void i_type_a_comment() {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Comments")).fill("Commenting ....");
    }
    @And("I click on the submit button")
    public void i_click_on_the_submit_button() {
        Page.WaitForSelectorOptions options = new Page.WaitForSelectorOptions().setTimeout(5000);

        //wait for the button to load
        browserManager.page.waitForSelector("input[value='SUBMIT']", options);

        //Once loaded, click on button
        browserManager.page.click("input[value='SUBMIT']");

        //browserManager.page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("SUBMIT")).click();
    }
    @Then("I should be presented with a successful contact us submission message")
    public void i_should_be_presented_with_a_successful_contact_us_submission_message() {
        browserManager.page.waitForSelector("#contact_reply h1", new Page.WaitForSelectorOptions().setTimeout(5000));

        Locator locator = browserManager.page.locator("#contact_reply h1");
        assertThat(locator).isVisible();
        assertThat(locator).hasText("Thank You for your Message!");
        //getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Thank You for your Message!"))
    }

    @Then("I should be presented with a unsuccessful contact us submission message")
    public void i_should_be_presented_with_a_unsuccessful_contact_us_submission_message() {
        browserManager.page.waitForSelector("body");

        Locator bodyElement = browserManager.page.locator("body");

        String bodyText = bodyElement.textContent();

        Pattern pattern = Pattern.compile("Error: (all fields are required|Invalid email address)");
        Matcher matcher = pattern.matcher(bodyText);
        assertTrue(matcher.find(), "The body text does not match the expected error message. Found Text: " + bodyText);
    }

    @And("I type a specific first name {string}")
    public void i_type_a_specific_first_name(String fistName) {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name")).fill(fistName);
    }
    @And("I type a specific last name {string}")
    public void i_type_a_specific_last_name(String lastName) {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name")).fill(lastName);
    }
    @And("I enter a specific email address {string}")
    public void i_enter_a_specific_email_address(String emailAddress) {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email Address")).fill(emailAddress);
    }
    @And("I type a specific text {string} and a number {int} within the comment input field")
    public void i_type_a_specific_text_and_a_number_within_the_comment_input_field(String word, Integer number) {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Comments")).fill(word + " " + number);
    }

    //RANDOM DATA - DATA FAKER
    @And("I type a random first name")
    public void i_type_a_random_first_name() {
        String randomFirstName = faker.name().firstName();
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name")).fill(randomFirstName);
    }
    @And("I type a random last name")
    public void i_type_a_random_last_name() {
        String randomLastName = faker.name().lastName();
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name")).fill(randomLastName);
    }
    @And("I enter a random email address")
    public void i_enter_a_random_email_address() {
        String randomEmail = faker.internet().emailAddress();
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email Address")).fill(randomEmail);
    }

    //SCENARIO OUTLINE
    @And("I type a first name {word} and a last name {word}")
    public void i_type_a_first_name_john_and_a_last_name_jones(String firstName, String lastName) {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name")).fill(firstName);
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name")).fill(lastName);
    }
    @And("I type a email address {string} and a comment {string}")
    public void i_type_a_email_address_and_a_comment(String email, String comment) {
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email Address")).fill(email);
        browserManager.page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Comments")).fill(comment);
    }
    @Then("I should be presented with header text {string}")
    public void i_should_be_presented_with_header_text(String message) {
        //wait for the target element
        browserManager.page.waitForSelector("//h1 | //body");

        // get all elements inner text
        List<String> texts = browserManager.page.locator("//h1 | //body").allInnerTexts();

        //Variable to store the found text
        String foundText = "";

        // Check if any of the texts include the expected message
        boolean found = false;
        for (String text: texts) {
            if (text.contains(message)) {
                foundText = text;
                found = true;
                break;
            } else {
                foundText = text;
            }
        }

        //Perform an assertion
        assertTrue(found, "The element does not contain the expected message. Expected message: " + foundText + ", to be equal to: " + message);
    }
}

package com.cydeo.steps;

import com.cydeo.pages.LoginPage;
import com.cydeo.pages.SecurePage;
import com.cydeo.utilities.ConfigurationReader;
import com.cydeo.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.cydeo.utilities.BrowserUtils;
import org.testng.Assert;

public class LoginStepDefs {

    private final LoginPage loginPage = new LoginPage();
    private final SecurePage securePage = new SecurePage();

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        String url = ConfigurationReader.getProperty("url") + "login";
        Driver.getDriver().get(url);
    }

    @When("the user enters username {string} and password {string}")
    public void the_user_enters_username_and_password(String username, String password) {
        loginPage.usernameInput.clear();
        loginPage.usernameInput.sendKeys(username);
        loginPage.passwordInput.clear();
        loginPage.passwordInput.sendKeys(password);
    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
        loginPage.loginButton.click();
    }

    @Then("the user should see the secure area header {string}")
    public void the_user_should_see_the_secure_area_header(String expectedHeader) {
        BrowserUtils.waitForVisibility(securePage.headerText, 10);
        String actualHeader = securePage.headerText.getText();
        Assert.assertEquals(actualHeader, expectedHeader);
    }

    @Then("the success flash message should contain {string}")
    public void the_success_flash_message_should_contain(String expectedMessage) {
        BrowserUtils.waitForVisibility(securePage.flashMessage, 10);
        String actualMessage = securePage.flashMessage.getText();
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
                "Expected success message to contain '" + expectedMessage + "', but got: '" + actualMessage + "'");
    }

    @Then("the error flash message should contain {string}")
    public void the_error_flash_message_should_contain(String expectedMessage) {
        String actualMessage = loginPage.flashMessage.getText();
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
                "Expected error message to contain '" + expectedMessage + "', but got: '" + actualMessage + "'");
    }
}

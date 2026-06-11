package com.cydeo.steps;

import com.cydeo.pages.AddRemoveElementsPage;
import com.cydeo.utilities.ConfigurationReader;
import com.cydeo.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AddRemoveElementsStepDefs {

    private final AddRemoveElementsPage addRemovePage = new AddRemoveElementsPage();

    @Given("the user is on the add-remove elements page")
    public void the_user_is_on_the_add_remove_elements_page() {
        String url = ConfigurationReader.getProperty("url") + "add_remove_elements/";
        Driver.getDriver().get(url);
    }

    @Then("there should be {int} delete buttons displayed")
    public void there_should_be_delete_buttons_displayed(int expectedCount) {
        int actualCount = addRemovePage.deleteButtons.size();
        Assert.assertEquals(actualCount, expectedCount, 
                "Expected " + expectedCount + " delete buttons, but found: " + actualCount);
    }

    @When("the user clicks the add element button {int} times")
    public void the_user_clicks_the_add_element_button_times(int times) {
        for (int i = 0; i < times; i++) {
            addRemovePage.addElementButton.click();
        }
    }

    @When("the user clicks the first delete button")
    public void the_user_clicks_the_first_delete_button() {
        if (!addRemovePage.deleteButtons.isEmpty()) {
            addRemovePage.deleteButtons.get(0).click();
        } else {
            throw new RuntimeException("No delete buttons found to click!");
        }
    }
}

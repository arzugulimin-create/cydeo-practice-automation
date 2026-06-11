package com.cydeo.pages;

import com.cydeo.utilities.Driver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SecurePage {

    public SecurePage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(css = ".example h2")
    public WebElement headerText;

    @FindBy(id = "flash")
    public WebElement flashMessage;
}

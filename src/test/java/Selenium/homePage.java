package Selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class homePage {

    @FindBy(linkText = "Sign in")
    public WebElement signIn;
}

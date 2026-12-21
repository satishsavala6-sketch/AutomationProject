package Selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class dashboardPage {

    @FindBy(xpath="//h1[text()='Sales over the years']")
    public WebElement adminHeader;

    @FindBy(xpath="//h1[text()='My account']")
    public WebElement userHeader;
}

package Selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage {

    @FindBy(id="email")
    public WebElement email;

    @FindBy(xpath="//input[@id='password']")
    public WebElement password;

    @FindBy(className="btnSubmit")
    public WebElement loginBtn;

//    public void login(){
//        loginPage lp = PageFactory.initElements(driver, loginPage.class);
//        lp.email.sendKeys(u);
//        lp.password.sendKeys(p);
//        lp.loginBtn.click();
//    }
}

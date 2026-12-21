package Framework.Elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginPage {
    WebDriver driver;

    public loginPage(WebDriver dr){
        driver = dr;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="email")
    public WebElement email;

    @FindBy(xpath="//input[@data-test='password']")
    public WebElement password;

    @FindBy(className = "btnSubmit")
    public WebElement loginBtn;

    public void login(String mail, String pwd){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOf(email));
        email.sendKeys(mail);
        password.sendKeys(pwd);
        loginBtn.click();
    }
}

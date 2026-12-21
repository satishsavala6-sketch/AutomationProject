package Framework.Elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class dashboardPage {
    WebDriver driver;

    Logger log = LoggerFactory.getLogger(homePage.class);

    public dashboardPage(WebDriver dr){
        driver = dr;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//button[@data-test='nav-menu']")
    public WebElement navigationBtn;

    public void navigateMenu(String menu){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.urlContains("dashboard"));
        navigationBtn.click();

        String xpath = "//a[text()='"+menu+"']";

        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath(xpath)))).click();
        wait.until(ExpectedConditions.titleContains("Messages"));
        log.info("===== Clicked on "+menu+" ====");
    }
}

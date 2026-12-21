package Framework.Elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class messagesPage {

    WebDriver driver;

    Logger log = LoggerFactory.getLogger(homePage.class);

    public messagesPage(WebDriver dr){
        driver = dr;
        PageFactory.initElements(driver,this);
    }

    @FindBy(linkText="Details")
    public WebElement detailsBtn;

    @FindBy(xpath="//button[@data-test='reply-submit']")
    public WebElement replyBtn;

    @FindBy(className = "badge.rounded-pill.bg-warning")
    public WebElement msgStatus;

    @FindBy(id="message")
    public WebElement msgBody;

    public void respondToMsgs(String reply){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.urlContains("messages"));

        if(detailsBtn.isDisplayed()){
            log.info("===== We have messages to respond =====");
            detailsBtn.click();
            wait.until(ExpectedConditions.visibilityOf(replyBtn));
            msgBody.sendKeys(reply);
            replyBtn.click();
            wait.until(ExpectedConditions.textToBePresentInElement(msgStatus,"IN_PROGRESS"));
            log.info("===== Replied to the Message =====");
        }

        else{
            log.info("===== We dont have any messages to respond =====");
        }

    }
}

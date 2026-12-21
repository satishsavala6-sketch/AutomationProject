package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouseActions {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        WebElement email = driver.findElement(By.name("email"));
        Actions actions = new Actions(driver);
//        actions.sendKeys(email,"NIT745AM")
//                .doubleClick().contextClick().build().perform();
        actions.moveByOffset(50,200).contextClick()
                .build().perform();
    }
}

/*
Left Click - click()
Right Click - contextClick()
Double Click - doubleClick()
Scroll - moveToElement(), moveByOffset()
Drag And Drop - dragAndDrop(), dragAndDropBy()
Click and Hold - clickAndHold()
Release - release()
 */
package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class keyboardActions {

    @Test
    public void tc01(){
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        WebElement email = driver.findElement(By.name("email"));
        WebElement pwd = driver.findElement(By.name("pass"));

        Actions actions = new Actions(driver);
        actions.sendKeys(email,"Hello World!!!")
                .keyDown(Keys.CONTROL).sendKeys("a")  //ctrl+a
                .sendKeys("c").keyUp(Keys.CONTROL)
                .click(pwd).keyDown(Keys.CONTROL).sendKeys("v")
                .build().perform();
    }
}

/*
Press Key - keyDown()
Release Key - keyUp()
Type - sendKeys()

 */
package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class getAttribute {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/radio-button");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        WebElement yes = driver.findElement(By.xpath("//label[text()='Yes']"));
        WebElement no = driver.findElement(By.xpath("//label[text()='No']"));
        String value = no.getAttribute("class");
        if(value.contains("disabled")){
            System.out.println("No is disabled");
        }
        else no.click();
    }
}

package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class checkbox {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/checkbox");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        WebElement checkbox = driver.findElement(By.xpath("//span[@aria-label='Select Home']"));
        String value = checkbox.getAttribute("aria-checked");
        if(value.equalsIgnoreCase("true")){
            System.out.println("Checkbox is already checked");
        }
        else{
            checkbox.click();
        }
    }
}

package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class dragAndDrop {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://emicalculator.net/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        WebElement slider = driver.findElement(By.id("loanamountslider"));
        Actions actions = new Actions(driver);
        actions.dragAndDropBy(slider,50,0)
                .build().perform();
        actions.dragAndDropBy(slider,-50,0)
                .build().perform();
        Dimension dim = slider.getSize();
        int width = dim.getWidth();
        int height = dim.getHeight();
        System.out.println(width+"x"+height);
    }
}

package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class explicitWait {
    public static void main(String[] args) {
        String filePath = System.getProperty("user.dir")+"\\src\\main\\java\\theQAGuy007\\loading.html";
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get(filePath);
        driver.manage().window().maximize();
        driver.findElement(By.id("populate-text")).click();
        WebElement loading = driver.findElement(By.id("loader"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.attributeContains(loading, "style","none"));
        System.out.println("Loading done");

        filePath = System.getProperty("user.dir")+"\\src\\test\\java\\Selenium\\test.html";
        driver.navigate().to(filePath);
        driver.findElement(By.id("button")).click();
        WebElement text = driver.findElement(By.id("result"));

        wait.until(ExpectedConditions.textToBePresentInElement(text,"Hello World!!!"));
        System.out.println("Text Visible");

        driver.findElement(By.name("delay")).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        driver.navigate().to("https://practicesoftwaretesting.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        driver.findElement(By.linkText("Sign in")).click();
        wait.until(ExpectedConditions.titleContains("Login"));
        System.out.println("Login Screen");
    }
}

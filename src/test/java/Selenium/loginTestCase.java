package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class loginTestCase {

    @Parameters({"username","password"})
    @Test(description = "Login Test Case")
    public void tc01(String u, String p){
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
//        homePage hp = new homePage();
//        hp.signIn.click();
        homePage hp = PageFactory.initElements(driver, homePage.class);
        hp.signIn.click();

        loginPage lp = PageFactory.initElements(driver, loginPage.class);
        lp.email.sendKeys(u);
        lp.password.sendKeys(p);
        lp.loginBtn.click();

        dashboardPage dp = PageFactory.initElements(driver, dashboardPage.class);

//        if(dp.adminHeader.isDisplayed()){
//            System.out.println("Logged in as Admin");
//        }
//        else{
//            System.out.println("Logged in as User");
//        }
    }
}

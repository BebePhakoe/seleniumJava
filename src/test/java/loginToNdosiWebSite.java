import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class loginToNdosiWebSite {

    WebDriver driver;


    @Test
    public void loginWithValidDetails() {

        driver = new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();

        // Email
        driver.findElement(By.xpath("//input[@id='login-email']"))
                .sendKeys("Bibiphakoe@gmail.com");

// Password
        driver.findElement(By.xpath("//input[@id='login-password']"))
                .sendKeys("B@@loved19");

// Login Button
        driver.findElement(By.xpath("//button[@id='login-submit']"))
                .click();

        driver.findElement(By.xpath("//*[@id=\"root\"]")).isDisplayed();




    }

}


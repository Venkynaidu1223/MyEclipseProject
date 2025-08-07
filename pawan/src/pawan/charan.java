package pawan;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.support.ui.Select;

 // You can also use selectByIndex or selectByValue

public class charan {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open Gmail sign-up page
        driver.get("https://accounts.google.com/signup");

        // Enter first and last name
        WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
        firstName.sendKeys("venky");

        WebElement lastName = driver.findElement(By.id("lastName"));
        lastName.sendKeys("sankarasetty");

        // Click Next button
        WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Next']/parent::button")));
        nextButton.click();
        Thread.sleep(2000);
        WebElement month =  driver.findElement(By.xpath("//*[@id=\\\"month\\\"]/div/div[1]/div"));
        month.click();
        Thread.sleep(2000);
        WebElement red =  driver.findElement(By.xpath("//*[@id='month']/div/div[2]/ul/li[5]"));
        red.click();
        Thread.sleep(2000);
       // Thread.sleep(2000);
//        Thread.sleep(2000);
//        WebElement monthDropdown = driver.findElement(By.xpath("//*[@id=\"month\"]/div/div[1]/div")); // Replace with actual ID
//        monthDropdown.click();
//        Thread.sleep(1000);
//        WebElement xt = driver.findElement(By.xpath("//*[@id=\"month\"]/div/div[2]/ul/li[4]"));
//        xt.click();
        //Thread.sleep(2000);
        // You can also use selectByIndex or selectByValue
        
    }
}

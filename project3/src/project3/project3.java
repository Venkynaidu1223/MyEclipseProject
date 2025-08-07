package project3;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class project3 {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Open Gmail login page
        driver.get("https://accounts.google.com/signin/v2/identifier?service=mail");

        // Enter email
        WebElement emailField = driver.findElement(By.id("identifierId"));
        emailField.sendKeys("sg9588@srmist.com");

        // Click Next
        WebElement nextButton = driver.findElement(By.id("identifierNext"));
        nextButton.click();
    }
}


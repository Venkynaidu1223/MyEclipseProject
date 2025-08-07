
package venky;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class venky {
    public static void main(String[] args) {
        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver.exe");

        // Optional Chrome options
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);

        // Maximize browser window
        driver.manage().window().maximize();

        // Navigate to Gmail login page
        driver.get("https://accounts.google.com/signin");

        // Locate the username/email input field
        WebElement usernameField = driver.findElement(By.xpath("//input[@type='email']"));

        // Type a sample email (optional)
        usernameField.sendKeys("your.email@example.com");
    }
}

package abhibus;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Bus {
    public static void main(String[] args) throws InterruptedException {
        // Set path to Edge WebDriver
        System.setProperty("webdriver.edge.driver", "C:\\Users\\sankarasetty.venka\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        // Create EdgeOptions if needed
        EdgeOptions options = new EdgeOptions();
        WebDriver driver = new EdgeDriver(options);
        driver.manage().window().maximize();

        // Wait setup
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open calculator page
        driver.get("https://testsheepnz.github.io/BasicCalculator.html");

        // Input first number
        WebElement number1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("number1Field")));
        number1.sendKeys("7");

        // Input second number
        WebElement number2 = driver.findElement(By.id("number2Field"));
        number2.sendKeys("7");

        // Select operation (Multiply)
        WebElement operationDropdown = driver.findElement(By.id("selectOperationDropdown"));
        operationDropdown.click();
        WebElement multiplyOption = driver.findElement(By.xpath("//option[text()='Multiply']"));
        multiplyOption.click();

        // Click Calculate
        WebElement calculateButton = driver.findElement(By.id("calculateButton"));
        calculateButton.click();

        // Get result
        WebElement resultField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("numberAnswerField")));
        System.out.println("Result: " + resultField.getAttribute("value"));

        // Close browser
        driver.quit();
    }
}

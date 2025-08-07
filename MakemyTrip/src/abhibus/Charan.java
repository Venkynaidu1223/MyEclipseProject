package abhibus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class Charan {
    public static void main(String[] args) {
        // Set the path to your ChromeDriver
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64.zip\\chromedriver-win64");

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver();

        // Maximize the browser window
        driver.manage().window().maximize();

        // Open the main page
        driver.get("https://demoqa.com/browser-windows");

        // Store the current window handle
        String mainWindow = driver.getWindowHandle();

        // Click the button to open a new tab
        driver.findElement(By.id("tabButton")).click();

        // Get all window handles
        Set<String> allWindows = driver.getWindowHandles();

        // Switch to the new window
        for (String window : allWindows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // Print the title of the new tab
        System.out.println("New Tab Title: " + driver.getTitle());

        // Close the new tab
        driver.close();

        // Switch back to the main window
        driver.switchTo().window(mainWindow);

        // Print the title of the main window
        System.out.println("Main Window Title: " + driver.getTitle());

        // Close the browser
        driver.quit();
    }
}


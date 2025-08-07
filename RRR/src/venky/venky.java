package venky;
 
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
 
public class venky{
	public static void main(String[] args) {
		
		ChromeOptions options=new ChromeOptions();
		System.setProperty("webdriver.chrome.driver","C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64.zip\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		
	}
}
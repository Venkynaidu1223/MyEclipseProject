package project3;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class Charan {

	public static void main(String[] args)
	{
		ChromeOptions options= new ChromeOptions();
		System.setProperty("webdriver.chrome.driver","C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64.zip\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver(options);
		driver.get("https://accounts.google.com/signin/v2/identifier?service=mail");
		WebElement red=driver.findElement(By.id("identifierId"));
		red.sendKeys("venkysankarasetty@gmail.com");
		WebElement charan =driver.findElement(By.id("identifierNext"));
		charan.click();
				
	}

}

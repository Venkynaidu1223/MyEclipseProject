package abhibus;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RadioButton {
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
	    System.setProperty("webdriver.chrome.driver", "C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	    WebDriver driver = new ChromeDriver(options);
	    driver.manage().window().maximize();

	    // Open Gmail sign-up page
	    Thread.sleep(2000);
	    driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
	    Thread.sleep(2000);
	    WebElement red6 =  driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[3]/a"));
	    red6.click();
	    WebElement red7 =  driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/input"));
	    red7.click();
	    WebElement red8 =  driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[4]/a"));
	    red8.click();
	    WebElement red9 =  driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/span[1]/button"));
	    red9.click();
	    Thread.sleep(2000);
	    WebElement red10 =  driver.findElement(By.xpath("//*[@id=\"firstname\"]"));
	    red10.sendKeys("venky");
	    WebElement red11 =  driver.findElement(By.xpath("//*[@id=\"lastname\"]"));
	    red11.sendKeys("sankarasetty");
	    
	    WebElement red1 =  driver.findElement(By.xpath("//*[@id=\"email\"]"));
	    red1.sendKeys("venky123@gmail.com");
	    
	    WebElement red2 =  driver.findElement(By.xpath("//*[@id=\"age\"]"));
	    red2.sendKeys("7777");
	    
	    WebElement red3 =  driver.findElement(By.xpath("//*[@id=\"salary\"]"));
	    red3.sendKeys("-1300000000000000000");
	   
	    WebElement red4 =  driver.findElement(By.xpath("//*[@id=\"deparment\"]"));
	    red4.sendKeys("automation");
	   
	    WebElement orange1 =  driver.findElement(By.xpath("//*[@id=\"RegisterForm\"]/div[2]/input"));
	    orange1.click();
	    
	    Thread.sleep(1000);
	    WebElement orange2 =  driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[2]"));
	    orange2.click();
	    WebElement orange3 =  driver.findElement(By.xpath("//table[contains(@class, 'table-striped')]//tr//td[7]//a[@title='edit']"));
	    orange3.click();
	    Thread.sleep(3000);
	    WebElement orange4 =  driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[1]/div/input"));
	    orange4.sendKeys("venky");
	    WebElement yel1 =  driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[2]/div/input"));
	    yel1.sendKeys("sankarasetty");
	    WebElement yel2 =  driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[3]/div/input"));
	    yel2.sendKeys("venky123@gmail.com");
	    WebElement yel3 =  driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[4]/div/input"));
	    yel3.sendKeys("77777");
	    WebElement yel4 =  driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[5]/div/input"));
	    yel4.sendKeys("1234566789878127615241534");
	    WebElement yel5 =  driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[6]/div/input"));
	    yel5.sendKeys("automation");
	    WebElement yel7 =  driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[2]/input"));
	    yel7.click();
	    WebElement yel8 =  driver.findElement(By.xpath("/html/body/main/div/div/div[1]/div/div[1]/div/div/ul/li[5]/a"));
	    yel8.click();
	    
	    
	
//	    
	  
	  
	  
	  

	}

}

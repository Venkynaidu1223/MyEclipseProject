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

public class Tiger {

	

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
	  
	    /*WebElement red =  driver.findElement(By.id("fullname"));
	    red.sendKeys("venky sankarasetty");
	    WebElement red2 =  driver.findElement(By.id("email"));
	    red2.sendKeys("venkysankaraseety@gmail.com");
	    WebElement red3 =  driver.findElement(By.id("address"));
	    red3.sendKeys("palnadu , Andhra Pradesh");
	    WebElement red5 =  driver.findElement(By.id("password"));
	    red5.sendKeys("Charan");
	    WebElement red6 =  driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[2]/a"));
	    red6.click();,
	    WebElement red7 =  driver.findElement(By.xpath("//*[@id=\"c_bs_1\"]"));
	    red7.click();
	    WebElement red8 =  driver.findElement(By.xpath("//*[@id=\"c_bs_2\"]"));
	    red8.click();
	    WebElement red9 =  driver.findElement(By.xpath("//*[@id=\"bs_1\"]/span[1]"));
	    red9.click(); */
	    WebElement red9 =  driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[6]/a"));
	    red9.click();
	    WebElement red10 =  driver.findElement(By.xpath("/html/body/main/div/div/div[2]/p[1]/a"));
	    red10.click();
	    Thread.sleep(2000);
	    WebElement red11 =  driver.findElement(By.xpath("/html/body/main/section[1]/div/div/article/div/a"));
	    Thread.sleep(2000);
	    ((Actions) red11).doubleClick();
	    
	    
	    /*Actions a=new Actions(driver);
	    a.click();;
	    a.doubleClick(red9).perform();
	    WebElement red6 =  driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[3]"));
	    a.doubleClick(red6).perform();
	    a.doubleClick(red6).perform();
	    a.doubleClick(red6).perform();
	    a.doubleClick(red6).perform();
	    a.doubleClick(red6).perform();*/
	    
	 
	 
	  
	   

	}

}

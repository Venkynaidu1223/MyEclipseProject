package com.hclTech.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Newclass {
	WebDriver driver;

	@BeforeSuite()
	public void setup() {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Test()
	public void loginToGmail() throws InterruptedException {
		driver.get("https://accounts.google.com/");
		WebElement email = driver.findElement(By.id("identifierId"));
		email.sendKeys("your_email@gmail.com");
		driver.findElement(By.id("identifierNext")).click();
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("your_password");
		driver.findElement(By.id("passwordNext")).click();
		Thread.sleep(3000);
		System.out.println("Login test completed.");
	}

	@Test(priority = 2)
	public void disabledTest() {
		System.out.println("This test is disabled using enabled = false");
	}

	@Test(priority = 3)
	public void ignoredTestUsingJUnit() {
		System.out.println("This test will be ignored using @Ignore");
	}

	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}

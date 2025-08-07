
package com.hclTech.demo;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Flipkart {

	@Test
	public void loginTestWithReport() throws Exception {
		// Set path to ChromeDriver
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		// Setup ExtentReports
		ExtentSparkReporter spark = new ExtentSparkReporter("target/test-report.html");
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(spark);
		ExtentTest test = extent.createTest("SauceDemo Login Test");

		// Start browser
		WebDriver driver = new ChromeDriver();
		test.info("Browser launched");

		driver.get("https://www.saucedemo.com/");
		test.info("Navigated to SauceDemo");

		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		test.pass("Login submitted");

		Thread.sleep(2000);
		driver.quit();
		test.info("Browser closed");

		extent.flush();
	}
}

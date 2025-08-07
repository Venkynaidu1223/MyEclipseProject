package com.hcltechjunit.venky98;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Screenshot {

	@Test
	public void loginTestWithReport() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		ExtentSparkReporter spark = new ExtentSparkReporter("target/test-report.html");
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(spark);
		ExtentTest test = extent.createTest("SauceDemo Login Test");

		WebDriver driver = new ChromeDriver();
		test.info("Browser launched");

		driver.get("https://www.saucedemo.com/");
		test.info("Navigated to SauceDemo");

		driver.findElement(By.id("user-name")).sendKeys("stanwedard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		test.pass("Login submitted");

		// Take screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("target/screenshot.png");
		Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
		test.addScreenCaptureFromPath("screenshot.png");

		Thread.sleep(2000);
		driver.quit();
		test.info("Browser closed");

		extent.flush();
	}
}

package com.hclTech.demo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TextReader {

	WebDriver driver;

	@BeforeClass

	public void setup() {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.manage().window().maximize();

	}

	@Test

	public void runLoginTestsFromTxt() throws IOException {

		String txtFilePath = "C:\\Users\\sankarasetty.venka\\Downloads\\login_test_data.txt";

		BufferedReader reader = new BufferedReader(new FileReader(txtFilePath));

		String line;

		while ((line = reader.readLine()) != null) {

			String[] parts = line.split(",");

			if (parts.length != 3)
				continue;

			String username = parts[0].trim();

			String password = parts[1].trim();

			String expectedResult = parts[2].trim();

			testLogin(username, password, expectedResult);

		}

		reader.close();

	}

	public void testLogin(String username, String password, String expectedResult) {

		driver.get("https://www.saucedemo.com/");

		driver.findElement(By.id("user-name")).clear();

		driver.findElement(By.id("user-name")).sendKeys(username);

		driver.findElement(By.id("password")).clear();

		driver.findElement(By.id("password")).sendKeys(password);

		driver.findElement(By.id("login-button")).click();

		boolean loginSuccess = driver.getCurrentUrl().contains("inventory.html");

		if (expectedResult.equalsIgnoreCase("success")) {

			assert loginSuccess : "Expected success but login failed for user: " + username;

		} else {

			assert !loginSuccess : "Expected failure but login succeeded for user: " + username;

		}

		if (loginSuccess) {

			driver.findElement(By.id("react-burger-menu-btn")).click();

			driver.findElement(By.id("logout_sidebar_link")).click();

		}

	}

	@AfterClass

	public void tearDown() {

		driver.quit();

	}

}

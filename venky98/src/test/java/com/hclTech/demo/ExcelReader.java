package com.hclTech.demo;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelReader {

	public static void main(String[] args) throws Exception {

		// Set path to ChromeDriver
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\sankarasetty.venka\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

		// Load Excel file
		FileInputStream file = new FileInputStream(
				new File("C:\\Users\\sankarasetty.venka\\Downloads\\login_test_data.xlsx"));
		Workbook workbook = new XSSFWorkbook(file);
		Sheet sheet = workbook.getSheetAt(0);

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			if (row == null)
				continue;

			String username = getCellValue(row.getCell(0));
			String password = getCellValue(row.getCell(1));
			String expectedResult = getCellValue(row.getCell(2)).toLowerCase();

			driver.get("https://www.saucedemo.com/");
			Thread.sleep(2000);

			// Perform login
			driver.findElement(By.id("user-name")).clear();
			driver.findElement(By.id("user-name")).sendKeys(username);
			driver.findElement(By.id("password")).clear();
			driver.findElement(By.id("password")).sendKeys(password);
			driver.findElement(By.id("login-button")).click();

			boolean loginSuccess = driver.getCurrentUrl().contains("inventory.html");

			if (loginSuccess && expectedResult.equals("success")) {
				System.out.println("✅ Login successful as expected for user: " + username);
				driver.findElement(By.id("react-burger-menu-btn")).click();
				Thread.sleep(1000);
				driver.findElement(By.id("logout_sidebar_link")).click();
				Thread.sleep(1000);
			} else if (!loginSuccess && expectedResult.equals("failure")) {
				System.out.println("✅ Login failed as expected for user: " + username);
			} else {
				System.out.println("❌ Unexpected result for user: " + username + " | Expected: " + expectedResult
						+ " | Actual: " + (loginSuccess ? "success" : "failure"));
			}
		}

		driver.quit();
		workbook.close();
		file.close();
	}

	private static String getCellValue(Cell cell) {
		if (cell == null)
			return "";
		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringCellValue();
		case NUMERIC:
			return String.valueOf(cell.getNumericCellValue());
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case FORMULA:
			return cell.getCellFormula();
		default:
			return "";
		}
	}
}

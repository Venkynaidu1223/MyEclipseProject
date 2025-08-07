package com.hclTech.demo;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Excel {
	public static void main(String[] args) throws Exception {
		// Path to your Excel file
		FileInputStream file = new FileInputStream(
				new File("C:\\Users\\sankarasetty.venka\\Downloads\\test_cases (1).xlsx"));
		Workbook workbook = new XSSFWorkbook(file);
		Sheet sheet = workbook.getSheetAt(0);

		WebDriver driver = new ChromeDriver();

		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			String testCaseId = row.getCell(0).getStringCellValue();
			String description = row.getCell(1).getStringCellValue();
			String input = row.getCell(2).getStringCellValue();
			String expectedOutput = row.getCell(3).getStringCellValue();
			String status = row.getCell(4).getStringCellValue();

			System.out.println(
					testCaseId + " | " + description + " | " + input + " | " + expectedOutput + " | " + status);
		}

		workbook.close();
		file.close();
	}
}

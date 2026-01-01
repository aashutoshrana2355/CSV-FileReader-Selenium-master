package com.csvfilereader;

import java.io.FileReader;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import library.Resuablility;

import com.utility.Helper;

import au.com.bytecode.opencsv.CSVReader;

public class CSVFileReader {
	
	WebDriver driver;
	String filePath ="D:\\Automation\\CSV_FileReader\\TestData\\CsvData.csv";
	
	@BeforeTest
	public void csvReader() {
		
		driver = Helper.startBrowser("Edge");
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html");
		driver.navigate().refresh();
//		Resuablility.ssCaptured(driver, "Before test");
		
		
	}
	
	@Test
	public void locatorsTestingBlog() throws IOException, InterruptedException {
		
		CSVReader reader = new CSVReader(new FileReader(filePath));
		String [] csvCell ; 
		while((csvCell = reader.readNext()) != null) {
			
			String firstName = csvCell[0];
			String lastName = csvCell[1];
			String Email = csvCell[2];
			String Number = csvCell[3];
			String CompanyName = csvCell[4];
			driver.findElement(By.name("FirstName")).sendKeys(firstName);
			driver.findElement(By.name("LastName")).sendKeys(lastName);
			driver.findElement(By.name("EmailID")).sendKeys(Email);
			driver.findElement(By.name("MobNo")).sendKeys(Number);
			driver.findElement(By.name("Company")).sendKeys(CompanyName);
			driver.findElement(By.xpath("//input[@value='Submit']")).click();
		    driver.switchTo().alert().accept();
		    Thread.sleep(2000);
		    Resuablility.ssCaptured(driver, "Screenshot");
		
		}
		reader.close();
		
	}
	
	@AfterTest
	public void end() {
		
		driver.quit();
		
	}
	

}

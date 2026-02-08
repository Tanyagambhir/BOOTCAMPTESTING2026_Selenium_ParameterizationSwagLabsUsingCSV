package ParameterizationUsingCSV;

import java.io.FileReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import au.com.bytecode.opencsv.CSVReader;
import liabrary.Reuseability;
import utility.helper;

public class SwagLabsParameterization {
	String CsvPath = "C:\\csvdataset\\CSVDataset.csv";
	 
	WebDriver driver;
 
	@BeforeTest
	public void setUp() throws Exception {
		
		driver = helper.startBrowser("Chrome");
		driver.get("https://www.saucedemo.com/");
		driver.navigate().refresh();
		Reuseability.capturedScreenShot(driver, "Step 1. Login to Swag Labs Application ");
		
	}
	@Test
	public void locatorsTestingBlog() throws Exception {
	CSVReader reader = new CSVReader(new FileReader(CsvPath));
	String[] csvCell;
	while((csvCell = reader.readNext()) != null) {
		String UName = csvCell[0];
		String Password = csvCell[1];
	
		driver.findElement(By.name("user-name")).sendKeys(UName);
		driver.findElement(By.name("password")).sendKeys(Password);
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		driver.switchTo().alert().accept();
		Reuseability.capturedScreenShot(driver, "Step 2. Refresh the Application ");
	}
	reader.close();
	}
	@AfterMethod
	public void tearDown()  {
		driver.quit();
	}
	
	

}

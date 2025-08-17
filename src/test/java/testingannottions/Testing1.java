package testingannottions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testing1 {
	
	public WebDriver driver;
	@BeforeMethod
	public void element1() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.eci.gov.in/");
	}
	@Test
	public void element2() {
		WebElement element= driver.findElement(By.xpath("//img[@title='Electors']"));
		element.click();
	}
	@Test
	public void element3() {
		WebElement element=driver.findElement(By.xpath("//img[@title='Political Parties/Candidates']"));
		element.click();
	}
	@AfterMethod
	public void element4() {
		driver.close();
	}

}

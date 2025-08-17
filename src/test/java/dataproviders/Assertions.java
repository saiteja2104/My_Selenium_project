package dataproviders;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertions {
	WebDriver driver;
	@BeforeMethod
	public void navigatepg() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

	}

	@Test
	public void asserts() {
		String actualtitle=driver.getTitle();
		String expectedtitle="Facebook – log in";
		//Assert.assertEquals(actualtitle, expectedtitle, "page title doesn't match");
		SoftAssert softassert=new SoftAssert();
		softassert.assertEquals(actualtitle, expectedtitle, "page title doesn't match");
		
	
		driver.quit();
	}
}

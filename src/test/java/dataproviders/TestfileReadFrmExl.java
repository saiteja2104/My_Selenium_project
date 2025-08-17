package dataproviders;

import org.testng.annotations.Test;
import org.testng.asserts.IAssert;

import dev.failsafe.internal.util.Assert;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class TestfileReadFrmExl {
	@Test(dataProvider = "readdata",dataProviderClass = ReadDataFromExcel.class)
	public void testreadfrmxl(String Username,String Password) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement elmnt1=driver.findElement(By.xpath("//input[@name='username']"));
		WebElement elmnt2=driver.findElement(By.xpath("//input[@type='password']"));
		elmnt1.sendKeys(Username);
		elmnt2.sendKeys(Password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(5000);
		driver.close();
	}
	

}

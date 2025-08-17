package MySeleniumProject.MySeleniumProject;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


 
public class MyFirstTestng {
	@Test
	public void test() {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://igod.gov.in/sg/TS/E003/organizations");
	
	String parent=driver.getWindowHandle();
	
	
	WebElement click=driver.findElement(By.xpath("//a[@href='https://health.telangana.gov.in']"));
	click.click();
	
	
	Set<String> windows=driver.getWindowHandles();
	for(String tab:windows) {
		if(!tab.equals(parent));
		driver.switchTo().window(parent);
		
	}
	}

}

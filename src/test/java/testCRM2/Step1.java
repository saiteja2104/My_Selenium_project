package testCRM2;

import java.net.http.WebSocket;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Step1 {
	WebElement login;
	WebElement username;
	WebElement password;
	WebElement loginbtn;
	WebDriver driver;
	String parent;
	
	@BeforeTest
	public void start() {
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.freecrm.com");
		parent=driver.getWindowHandle();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}
		 
	
	@Test(priority = 1)
	public void test() {
	
		login=driver.findElement(By.xpath("//a[text()='Login']"));
		login.click();
		System.out.println(driver.getTitle());
	
		Set<String> windows=driver.getWindowHandles();
		for(String tab:windows) {
			if(!tab.equals(parent)) {
			driver.switchTo().window(tab);
			
			System.out.println(driver.getTitle());
			
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			  
	        // Wait for the element to be visible and get the WebElement
			//  username = driver.findElement(By.xpath("//input[@placeholder='Email']"));
	        WebElement userlocator = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Email']")));
	        
		//username=driver.findElement(By.xpath("//input[@placeholder='Email']"));
		
		userlocator.sendKeys("kumar.naresh155@gmail.com");
	}
	}
	}
}

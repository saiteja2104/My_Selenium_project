package waitsandwindowhandings;

import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicityWait {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://igod.gov.in/sg/TS/E003/organizations");
		
		
		WebElement image= driver.findElement(By.xpath("//a[@href=\"https://eagrimarket.telangana.gov.in\"]"));
		image.click();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
		Boolean load=driver.findElement(By.xpath("//img[@src=\"Images/logo.png\"]")).isDisplayed();
		System.out.println(load);
		
	}

}

package MySeleniumProject.MySeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowserWithReffLib {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		String title=driver.getTitle();
		System.out.println(title);
		WebElement enteremail=driver.findElement(By.name("email"));
		enteremail.sendKeys("123");
		WebElement Enteremail=driver.findElement(By.id("email"));
		Enteremail.sendKeys("25");
		WebElement forgotpwd=driver.findElement(By.linkText("Forgotten password?"));
		forgotpwd.click();
		
		
	}

}

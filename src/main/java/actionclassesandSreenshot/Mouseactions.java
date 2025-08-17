package actionclassesandSreenshot;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseactions {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Actions act=new Actions(driver);
		
		  driver.get("https://www.browserstack.com/guide/double-click-in-selenium");
		  WebElement element=driver.findElement(By.id("products-dd-toggle")); 
		  act.moveToElement(element).build().perform();
		 
		/*
		 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 * driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		 * 
		 * WebElement
		 * element1=driver.findElement(By.xpath("//*[@id=\"gallery\"]/li[1]/img"));
		 * WebElement element2=driver.findElement(By.id("trash"));
		 * act.dragAndDrop(element1, element2).build().perform();
		 */
	
		
		
	}

}

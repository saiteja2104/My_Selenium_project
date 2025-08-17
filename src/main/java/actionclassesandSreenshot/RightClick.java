package actionclassesandSreenshot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/cmf-coming-soon-store");
		WebElement d= driver.findElement(By.xpath("//input[@placeholder='Search for products, brands and more']"));
		Actions act=new Actions(driver);
		act.contextClick(d).build().perform();
	}	

}

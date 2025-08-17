package waitsandwindowhandings;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eci.gov.in/");
		//String parent=driver.getWindowHandle();
		WebElement element=driver.findElement(By.xpath("//img[@src='/newimg/icons/publication.png']"));
		element.click();
		/*
		 * boolean
		 * display=driver.findElement(By.xpath("//*[text()='Media']")).isDisplayed();
		 * System.out.println(display);
		 */
		
		
		/*
		 * WebDriverWait wait=new WebDriverWait(driver, 10);
		 * 
		 * wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(
		 * "//*[text()='Electors']")));
		 */
		 
		
		
			/*
			 * Set<String> windows =driver.getWindowHandles(); for(String tab:windows) {
			 * if(!tab.equals(parent)); driver.switchTo().window(parent); }
			 * driver.findElement(By.xpath("//*[text()='Winter beauty and grooming']")).
			 * click();
			 */
		 
	}

}

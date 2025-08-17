package actionclassesandSreenshot;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class drive {
	private  WebDriver driver;
	
	public WebDriver createdriver() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;

	}
 public void NavigatetoLink(String url) {
	 driver.get(url);
	 
 }
	public WebElement getWebElement(String xpath) {
		WebElement element=driver.findElement(By.xpath(xpath));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		boolean elementdisplayed=element.isDisplayed();
		if(!elementdisplayed) {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			
		}
		return element;
	}
	

}

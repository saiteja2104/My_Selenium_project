package Interviewxpath_practice;




import java.io.File;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v129.page.model.Screenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import waitsandwindowhandings.Fluentwait;



public class Xpath_Practice {
	public static void main(String[] args) throws Exception   {
		
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//	Thread.sleep(10000);
//	Actions act=new Actions(driver);
//	WebElement element1=driver.findElement(By.xpath("//*[text()='Login'][1]"));
//	act.moveToElement(element1).build().perform();
//	WebElement elmt2=driver.findElement(By.xpath("//*[text()='My Profile']"));
//	elmt2.click();
//	Wait <WebDriver> wait=new FluentWait<>(driver)
//			.withTimeout(Duration.ofSeconds(10))
//			.pollingEvery(Duration.ofSeconds(3))
//			.ignoring(NoSuchElementException.class);
//	WebElement elemnt3=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(@class,'_3n8fna1co _3n8fna15g')][1]/div/div/div/img")));
//	elemnt3.click();
//	WebDriverWait w1=new WebDriverWait(driver,Duration.ofSeconds(3));
//	WebElement we=w1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("bdbbchbb")));
//we.click();
//	WebElement element=driver.findElement(By.xpath("//*[text()='Min. 50% Off'][1]/parent::div/preceding-sibling::div/picture"));
//	element.click();
	TakesScreenshot screenshot = (TakesScreenshot) driver;

    // Call getScreenshotAs to capture the screenshot
    File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
    File destfile=new File("C:/Users/HOME/Pictures/Screenshots/Screensho123.png");
    FileUtils.copyFile(sourceFile, destfile);
	
}
}

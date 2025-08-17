package Javascript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class functions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.nseindia.com/");
//		
//		//js.executeScript("document.getElementById('tab2').click();");
//		
//		WebElement element=driver.findElement(By.xpath("//a[@id='board-meetings2']"));
//		JavascriptExecutor js=(JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,1000)","");
//		Thread.sleep(5000);
//		element.click();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		WebElement elem=driver.findElement(By.xpath("//div[@class='YBLJE4']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("document.getElementById('firstName').value='Saiteja'");
		js.executeScript("arguments[0].click()",elem);
	}

}

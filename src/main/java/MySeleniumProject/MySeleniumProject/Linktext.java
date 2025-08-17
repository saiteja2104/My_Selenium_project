package MySeleniumProject.MySeleniumProject;

import java.time.Duration;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linktext {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/links");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		WebElement textlink=driver.findElement(By.xpath("//a[text()='Home'][1]"));
		String winhan=driver.getWindowHandle();
		System.out.println(winhan);
		textlink.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		boolean image =driver.findElement(By.xpath("//img[@src='/images/Toolsqa.jpg']")).isDisplayed();
		System.out.println("image displayed"+image);
		driver.switchTo().window(winhan);
		Set<String> windows= driver.getWindowHandles();
		for (String tabs:windows) {
			if(!tabs.equalsIgnoreCase(winhan)) {
				driver.switchTo().window(tabs);
				}
			}
	}

}

package MySeleniumProject.MySeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobuttons {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/radio-button");
		WebElement Radiobutton = driver
				.findElement(By.xpath("//label[@class='custom-control-label'][@for=\"yesRadio\"]"));
		Radiobutton.click();
		WebElement Radiobutton1 = driver
				.findElement(By.xpath("//label[@class='custom-control-label'][@for='impressiveRadio']"));
		Radiobutton1.click();
	}

}

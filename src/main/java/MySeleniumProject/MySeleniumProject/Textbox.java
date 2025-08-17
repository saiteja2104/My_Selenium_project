package MySeleniumProject.MySeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Textbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/text-box");
		WebElement textbox=driver.findElement(By.xpath("//input[@autocomplete=\"off\"][@placeholder=\"Full Name\"]"));
		textbox.sendKeys("zxcv");
		WebElement textbox1=driver.findElement(By.xpath("//input[@autocomplete=\"off\"][@placeholder=\"name@example.com\"]"));
		textbox1.sendKeys("qwer@gmail.com");
		WebElement textbox2=driver.findElement(By.xpath("//textarea[@placeholder='Current Address']"));
		textbox2.sendKeys("asd");
		WebElement textbox3=driver.findElement(By.xpath("//textarea[@rows='5'][@id='permanentAddress']"));
		textbox3.sendKeys("mnb");
		Thread.sleep(6000);
		WebElement button=driver.findElement(By.xpath("//button[@id='submit']"));
		button.click();
	}

}

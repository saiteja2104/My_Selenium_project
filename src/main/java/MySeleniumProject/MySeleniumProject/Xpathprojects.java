package MySeleniumProject.MySeleniumProject;

import org.openqa.selenium.chrome.ChromeDriver;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Xpathprojects {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		//WebElement Shirts=driver.findElement(By.xpath("//div[@class='zlQd20 _1eDlvI']"));
		//Shirts.click();
		//WebElement model=driver.findElement(By.xpath("//input[@autocomplete=\"off\"]"));
		WebElement Shoes=driver.findElement(By.xpath("//a[@class=\"wsejfv\"]"));
		Shoes.click();
		
		
	}

}

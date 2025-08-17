package MySeleniumProject.MySeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/buttons");
		
		
		WebElement doubleclick=driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));
		Actions act=new Actions(driver);
		act.doubleClick(doubleclick).perform();
		WebElement rightclick=driver.findElement(By.xpath("//button[@id='rightClickBtn']"));
		act.contextClick(rightclick).perform();
		WebElement click=driver.findElement(By.xpath("//button[text()='Click Me']"));
		act.click(click);
	}

}

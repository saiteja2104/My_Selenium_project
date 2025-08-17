package MySeleniumProject.MySeleniumProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FormFilling {
	static WebDriver driver;
	public static void main(String[] args) {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement firstname=getWebElement("//input[@placeholder='First Name']");
		WebElement Secondname=getWebElement("//input[@placeholder='Last Name']");
		WebElement gmail=getWebElement("//input[@placeholder='name@example.com']");
		WebElement gender=getWebElement("//label[@for='gender-radio-1']");
		WebElement Mobilenumber=getWebElement("//input[@placeholder='Mobile Number']");
		
		WebElement Subject=getWebElement("//div[contains(@class,'multi css-1hwfws3')]");
		WebElement hobbies=getWebElement("//label[@for='hobbies-checkbox-1']");
		WebElement uploadpicture=getWebElement("//input[@id='uploadPicture']");
		WebElement address=getWebElement("//textarea[@placeholder='Current Address']");
		WebElement submit=getWebElement("//button[@id=\"submit\"]");
		
		filltextbox(firstname,"dsahj");
		filltextbox(Secondname,"zxc");
		filltextbox(gmail,"asd@gmail.com");
		filltextbox(Mobilenumber,"9876543210");
		filltextbox(Subject,"I am The One");
		filltextbox(address,"INDIA");
		filltextbox(uploadpicture,"C:\\Users\\HOME\\\\Pictures\\Download\\WhatsApp Image 2023-01-26 at 4.43.54 PM.jpeg");
		clickbutton(gender);
		clickbutton(hobbies);
		clickbutton(submit);
		
		
		
		
	}
	
	public static WebElement getWebElement(String xpath) {
		WebElement element=driver.findElement(By.xpath(xpath));
		return element;
	}
	public static void  filltextbox(WebElement element,String text) {
		element.sendKeys(text);
		
	}
	public static void clickbutton(WebElement button) {
		
		 
		button.click();
	}
}

package testCRM;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Step2 extends Step1 {
	WebElement login;
	WebElement username;
	WebElement password;
	WebElement loginbtn;
	
	public void findelements() {
		
		login=getwebelements("//a[text()='Login']");
		username=getwebelements("//input[@placeholder='Email']");
		password=getwebelements("//input[@placeholder='Password']");
		loginbtn=getwebelements("//div[text()='Login']");
		
	}
	@BeforeClass
	public void init() throws IOException {
		propfile();
	}
	 
	@Test(priority = 1)
	public void clickloginonhmpg() {
		login.click();
	}
	@Test(priority = 2)
	public void userpass() {
		username.sendKeys(prop.getProperty("username"));
		password.sendKeys(prop.getProperty("password"));
	}
	@Test(priority = 3)
	public void loginbtn() {
		loginbtn.click();
	}
	
	
	
	
	}



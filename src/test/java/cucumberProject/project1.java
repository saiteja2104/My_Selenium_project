package cucumberProject;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class project1 {
	WebDriver driver;
	String parent;

	@Given("user navigate to url")
	public void function1() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.freecrm.com");
		parent=driver.getWindowHandle();
	}
	
	public WebElement waitforelement(String xpath) {
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		Wait<WebDriver> wait=new FluentWait<>(driver)
				.pollingEvery(Duration.ofSeconds(10))
				.withTimeout(Duration.ofSeconds(3))
				.ignoring(NoSuchMethodException.class);
				
		WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		return element ;
	}
	

	@And("user need to click loginbtn")
	public void clickloginbtn() {
		
		WebElement login = waitforelement("//a[text()='Login']");
				//("//a[text()='Login']"));
		login.click();
	}
	
	public void windowswitch() {
		Set<String> windows=driver.getWindowHandles();
		for(String tab:windows) {
			if(!tab.equals(parent)) {
				driver.switchTo().window(tab);
			}
		}
	}
	
	@When("user enter {string} and {string} on loginpage")
	public void user_enter_and_on_loginpage(String usernames, String passwords) {
	    
		windowswitch();
		WebElement username = waitforelement("//input[@placeholder='Email']");
		username.sendKeys(usernames);
		WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		
		password.sendKeys(passwords);
		
	}

//	@When("user enter a {string}  and {string} on loginpage")
//	public void logindetails(String usernames, String passwords) {
//		windowswitch();
//		WebElement username = waitforelement("//input[@placeholder='Email']");
//		username.sendKeys(usernames);
//		WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
//		password.sendKeys(passwords);
//	}

	@And ("user click a loginn btn")
	public void loginbtn() {
		WebElement loginpgbtn = waitforelement("//div[text()='Login']");
		loginpgbtn.click();

	}
	
	@Then("user able to see a home page")
	public void verifyhmpg() {
		WebElement verifycrmlogo = waitforelement("//div[@class='header item']");
		verifycrmlogo.isDisplayed();
		
	}
	 @When("click on settings button")
	 public void clic_on_setg_btn() {
		 WebElement button=waitforelement("//div[@role='listbox']");
		 button.click();
	 }
	 @Then("click a logout btn")
	 public void logout() {
		 driver.findElement(By.xpath("//span[text()='Log Out']")).click();
		 driver.quit();
		 
	 }

	@Given("I want to write a step with precondition")
	public void i_want_to_write_a_step_with_precondition() {
		System.out.println("....I want to write a step with precondition");
	}

	@Given("some other precondition")
	public void some_other_precondition() {
		System.out.println("...some other precondition");
	}

	@When("I complete action")
	public void i_complete_action() {
		System.out.println(".....I complete action");
	}

	@When("some other action")
	public void some_other_action() {
		System.out.println(".....some other action");
	}

	@When("yet another action")
	public void yet_another_action() {
		System.out.println("...yet another action");
	}

	@Then("I validate the outcomes")
	public void i_validate_the_outcomes() {
		System.out.println(".....I validate the outcomes");
	}

	@Then("check more outcomes")
	public void check_more_outcomes() {
		System.out.println("check more outcomes");
	}
	@Given("open the test")
	public void testn() {
		System.out.println("...test....");
	}
	
}

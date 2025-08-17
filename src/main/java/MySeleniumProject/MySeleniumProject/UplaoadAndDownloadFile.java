package MySeleniumProject.MySeleniumProject;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UplaoadAndDownloadFile {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/upload-download");
		WebElement uploadimage = driver.findElement(By.xpath("//input[@id=\"uploadFile\"]"));
		uploadimage.sendKeys("C:\\\\Users\\\\HOME\\\\Downloads\\\\uplaod");
	}

}

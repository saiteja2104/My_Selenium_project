package testCRM;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Step1 {
	public Properties prop;
	public WebDriver driver;
	
	public void driveinit() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	public void propfile() throws IOException {
		prop=new Properties();
		String projectpath=System.getProperty("user.dir");
		String configpath=projectpath+File.separator+"propfile"+File.separator+"file.properties";
		FileInputStream fis=new FileInputStream(configpath);
		prop.load(fis);
		driver.get(prop.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	public WebElement getwebelements(String xpath) {
		WebElement element=driver.findElement(By.xpath(xpath));
		return element;
	}
	

}

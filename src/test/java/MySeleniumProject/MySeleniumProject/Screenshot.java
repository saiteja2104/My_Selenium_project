package MySeleniumProject.MySeleniumProject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Screenshot {
	@Test
	public void getScreenshot() throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.browserstack.com/guide/take-screenshots-in-selenium");
		TakesScreenshot sc=(TakesScreenshot)driver;
		
		byte[] folder=sc.getScreenshotAs(OutputType.BYTES);
		File destfile=new File("C:/Users/HOME/Pictures/Screenshots/Screenshotimg321.png");
		FileOutputStream fos=new FileOutputStream(destfile);
		fos.write(folder);
		fos.close();
		System.out.println("screenshot successfully");
	    driver.quit();
	    
		
		
	}
	@Test
	public void test1() {
		System.out.println("testing1");
		
	}

}

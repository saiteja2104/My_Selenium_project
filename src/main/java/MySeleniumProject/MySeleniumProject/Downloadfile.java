package MySeleniumProject.MySeleniumProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

import org.openqa.selenium.By;

public class Downloadfile {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
       
            // Navigate to the webpage with the download link
            driver.get("https://demoqa.com/upload-download"); // Example download site

            // Trigger the file download (use an appropriate locator for your file)
            WebElement dowloadbut=driver.findElement(By.xpath("//a[@id=\"downloadButton\"]"));
            dowloadbut.click();

            // Wait for the file to download (adjust sleep time as needed)
            Thread.sleep(10000);

            // Verify if the file is downloaded
            String expectedFileName = "sample.pdf"; // Replace with the actual file name
            String downloadDir = "C:\\Users\\HOME\\Downloads\\uplaod";
            File downloadedFile = new File(downloadDir + "/" + expectedFileName);

            if (downloadedFile.exists()) {
                System.out.println("File downloaded successfully: " + downloadedFile.getAbsolutePath());
            } else {
                System.out.println("File download failed.");
            }
            // Quit the driver
           
		  }

	}



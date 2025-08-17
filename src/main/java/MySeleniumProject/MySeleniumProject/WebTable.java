package MySeleniumProject.MySeleniumProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {
	public static void main(String[] args) {
		
		  WebDriver driver=new ChromeDriver();
		  driver.get("https://demoqa.com/webtables");
		  driver.manage().window().maximize(); 
		  List<WebElement> NoofRows=driver.findElements(By.xpath("//div[@class=\"rt-tbody\"]/div")); 
		  int Rows=NoofRows.size(); System.out.println(Rows);
		  
		  for(int i=0;i<=Rows;i++) { List<WebElement>
		  rowdata=driver.findElements(By.xpath("//div[@class=\"rt-tbody\"]/div["+i+"]/div/div")); 
		  for(WebElement Column:rowdata) {
		  System.out.println(Column.getText());
		  
		  } }
		 
		/*
		 * WebDriver driver=new ChromeDriver(); driver.manage().window().maximize();
		 * driver.get("https://www.nseindia.com/"); List<WebElement>
		 * stock=driver.findElements(By.xpath("//table[@id=\"tab1Ganier\"]/tbody/tr"));
		 * int getsize=stock.size(); System.out.println(getsize); for (int
		 * i=0;i<=getsize;i++) { List<WebElement>
		 * Row=driver.findElements(By.xpath("//table[@id=\"tab1Ganier\"]/tbody/tr["+i+
		 * "]/td")); for(WebElement Cell:Row) { System.out.println(Cell.getText());
		 * 
		 * } }
		 */		
		
	}

}

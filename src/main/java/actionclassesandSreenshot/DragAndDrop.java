package actionclassesandSreenshot;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class DragAndDrop {
	public static void main(String[] args) {
		drive obj= new drive();
		
		WebDriver driver=obj.createdriver();
		obj.NavigatetoLink("https://demoqa.com/droppable");
		WebElement source =obj.getWebElement("//div[text()='Drag me']");
		
		
		
		WebElement target=obj.getWebElement("//div[@class='drop-box ui-droppable'][@id='droppable']//p[text()='Drop here'][1]");
		//wait.until(ExpectedConditions.elementToBeClickable(target));
		Actions action = new Actions(driver);
		action.dragAndDrop(source, target).build().perform();
		
		
	}

}//div[@class='drop-box ui-droppable'][@id='droppable']

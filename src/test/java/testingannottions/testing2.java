package testingannottions;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class testing2 {
	@DataProvider(name="enable")
	public Object[][] display(){
		Object[][] data= {{"display"}};
		System.out.println(data);
		return null;
		

}
	@Test(dataProvider = "enable")
	public void method() {
		System.out.println("example");
		
	}
}

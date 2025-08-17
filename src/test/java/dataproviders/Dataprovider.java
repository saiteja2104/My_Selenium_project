package dataproviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider {
	@DataProvider(name="dataproviders")
	public Object[][] getAccountdetails(){
		Object[][] data= {{"sai","acno=23643"},{"anil","acno=957859"},{"praveen","acno=757584"}};
		return data;
	}
	@Test(dataProvider = "dataproviders")
	public void test1(String users,String Data) {
		System.out.println(users);
		System.out.println(Data);
	}

}

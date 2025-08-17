package testingannottions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestngAnnotations {
	@BeforeClass
	public void BeforeClassExample() {
		System.out.println("BeforeClassExample");
	}
	@AfterClass
	public void AfterClassExample() {
		System.out.println("AfterClassExample");
	}
	@Test
	public void Test1Example() {
		System.out.println("Test1Example");
	}
	@AfterTest
	public void AfterTestExample() {
		System.out.println("AfterTestExample");
	}
	@BeforeMethod
	public void BeforeMethodExample() {
		System.out.println("BeforeMethodExample");
	}
	@BeforeTest
	public void BeforeTestsExample() {
		System.out.println("BeforeTestExample");
	}
	@AfterMethod
	public void AfterMethodExample() {
		System.out.println("AfterMethodExample");
	}
	@Test
	public void Test2Example() {
		System.out.println("Test2Example");
	}
	
	

}

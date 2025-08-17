package cucumberProject;

import io.cucumber.java.Before;

public class Hooks {
	@Before(order =1)
	public void driverinitialization() {
		System.out.println("...order1.....");
	}
	@Before(order=2)
	public void url() {
		System.out.println(".....order 2.......");
		
	}

}

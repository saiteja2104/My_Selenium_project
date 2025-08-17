package Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Text is startd");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test is on success");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test is on failure");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Tets is skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("Failure within suucces percent");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("Failed with timeout");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Onstart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("OnFinish");
	}
	
	
	

}

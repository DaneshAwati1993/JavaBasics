package Day_46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener

{

	public void onStart(ITestContext Context) {

		System.out.println("Test Execution is Started..........");
		
		  }
	
	public void onTestStart(ITestResult result) {

		System.out.println("Testing Started..........");
	}

	  
	public void onTestSuccess(ITestResult result) {

		System.out.println("Test Success..........");
	}
	  
	public void onTestFailure(ITestResult result) {

		System.out.println("Test Failed..........");
		  }
	  
	public void onTestSkipped(ITestResult result) {

		System.out.println("Test Skipped..........");
		  }
	
	public void onFinish(ITestContext Context) {

		System.out.println("Test Execution is Completed..........");
	}
	  
	  
}

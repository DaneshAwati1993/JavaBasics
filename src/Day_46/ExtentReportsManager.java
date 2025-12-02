package Day_46;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportsManager  implements ITestListener

{

	public ExtentSparkReporter sparkReporter;	//UI of the Reports
	public ExtentReports extent;				//Populate common info of the Report
	public ExtentTest test;						//Creating test case entries in the reports and update status of teh test methods 

	
	public void onStart(ITestContext Context) {

		sparkReporter =new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/MyReport.html");
		
		sparkReporter.config().setDocumentTitle("Automation Reports"); //document title
		sparkReporter.config().setReportName("Functional Testing");		//Report name
		sparkReporter.config().setTheme(Theme.STANDARD);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("ComputerName", "Local");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("TestrName", "Danesh");
		extent.setSystemInfo("OS", "Windows11");
		extent.setSystemInfo("Browser", "chrome");

		  }
	  
	public void onTestSuccess(ITestResult result) {

		test=extent.createTest(result.getName());		//Create new entry in reports
		test.log(Status.PASS, "Test Case is Passed is :" +result.getName());		//Update status
		}
	  
	public void onTestFailure(ITestResult result) {
		
		test=extent.createTest(result.getName());		//Create new entry in reports
		test.log(Status.FAIL, "Test Case is Failed is :" +result.getName());		//Update status
		test.log(Status.FAIL, "Test Case is Failed is :" +result.getThrowable());
		  }
	  
	public void onTestSkipped(ITestResult result) {
		test=extent.createTest(result.getName());		//Create new entry in reports
		test.log(Status.PASS, "Test Case is Passed is :" +result.getName());		//Update status
		  }
	
	public void onFinish(ITestContext Context) {

		extent.flush();
	}
}

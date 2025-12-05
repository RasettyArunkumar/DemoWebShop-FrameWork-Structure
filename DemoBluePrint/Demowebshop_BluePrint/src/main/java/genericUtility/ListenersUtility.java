package genericUtility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ListenersUtility extends BaseClassUtility implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		test=eReport.createTest(result.getName());
		test.log(Status.INFO, " Test execution is started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test=eReport.createTest(result.getName());
		test.log(Status.INFO, " Test execution is Success");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
	
		spark=new ExtentSparkReporter("./Html_report/"+jutil.getSystemTime()+".html");
		eReport=new ExtentReports();
		eReport.attachReporter(spark);
		
		ExtentTest test=eReport.createTest(result.getName());
		
		test.log(Status.FAIL, " Test Script is failed");
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		
		test.addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64));
		
		try {
		wutil.getScreenshot(driver);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test=eReport.createTest(result.getName());
		test.log(Status.INFO, " Test execution is Success");
	}




	
}

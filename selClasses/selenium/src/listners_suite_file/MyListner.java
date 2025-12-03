package listners_suite_file;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;



public class MyListner extends BaseClass implements ITestListener{

	@Override
	public void onTestSuccess(ITestResult result) {
		String success=result.getName();
		Reporter.log(success+" has been passed"+"\n",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String fail = result.getName();
		String	time=LocalDateTime.now().toString().replace(":", "-");
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./listners_Screenshots/"+fail+time+".png");
		
		Reporter.log(fail +" has been failed and taken screenshot"+"\n",true);
		
		try {
			org.openqa.selenium.io.FileHandler.copy(temp, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
		}

	@Override
	public void onTestSkipped(ITestResult result) {
		String skip=result.getName();
		Reporter.log(skip+" has been skipped "+"\n",true);
	}

	

	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return ITestListener.super.isEnabled();
	}
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
	}
	
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

	@Override
	public void launch() {
		// TODO Auto-generated method stub
		super.launch();
	}

	@Override
	public void shutDown() {
		// TODO Auto-generated method stub
		super.shutDown();
	}

	@Override
	public void login() {
		// TODO Auto-generated method stub
		super.login();
	}

	@Override
	public void logout() {
		// TODO Auto-generated method stub
		super.logout();
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}

	
}

package iretryAnalyzer;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {
	private int count=0;
	private int maxTry=2;

	@Override
	public boolean retry(ITestResult result) {
		if(count<maxTry) {
			System.out.print(count+1+".");
			count++;
			
			return true;
		}
		return false;
	}

}

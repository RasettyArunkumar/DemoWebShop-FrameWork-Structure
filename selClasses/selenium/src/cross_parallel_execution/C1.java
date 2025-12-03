package cross_parallel_execution;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class C1 extends BaseCrossClass {


	@Test(groups = {"smoke"})
	public void m1() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m1 method from c1", true);
	}

	@Test(groups = {"Regression"})
	public void m2() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m2 method from c1", true);
	}

	@Test(groups = {"smoke","Regression","functional"})
	void m3() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m3 method from c1", true);
	}
}

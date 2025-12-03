package parallel_group_Execution;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class C2 extends BaseClass {
	@Test(groups = {"smoke"})
	void m4() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m4 method from c2", true);
	}

	@Test(groups = {"Regression"})
	void m5() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m5 method from c2", true);
	}

	@Test(groups = {"Regression"})
	void m6() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m6 method from c2", true);
	}
}

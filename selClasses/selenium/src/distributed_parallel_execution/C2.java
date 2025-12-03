package distributed_parallel_execution;

import org.testng.Reporter;
import org.testng.annotations.Test;

import parallel_group_Execution.BaseClass;

public class C2 extends BaseClass2{
	@Test
	void m4() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m4 method from c2", true);
	}

	@Test
	void m5() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m5 method from c2", true);
	}

	@Test
	void m6() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m6 method from c2", true);
	}
}

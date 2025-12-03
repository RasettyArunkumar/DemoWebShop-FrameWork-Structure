package listners_suite_file;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class C2 extends BaseClass {
	@Test
	void m4() {
		Assert.fail();
		Reporter.log("m4 method from c2", true);
	}

	@Test(dependsOnMethods = "m4")
	void m5() {
	
		Reporter.log("m5 method from c2", true);
	}

	@Test
	void m6() {
	
		Reporter.log("m6 method from c2", true);
	}
}

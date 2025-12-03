package listners;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListnerImplementation.class)
public class C1 extends BaseClass {


	@Test
	public void m1() {
		Assert.fail();
		Reporter.log("m1 method from c1", true);
	}

	@Test(dependsOnMethods = "m1")
	public void m2() {
		
		Reporter.log("m2 method from c1", true);
	}

	@Test
	void m3() {
		
		Reporter.log("m3 method from c1", true);
	}
}

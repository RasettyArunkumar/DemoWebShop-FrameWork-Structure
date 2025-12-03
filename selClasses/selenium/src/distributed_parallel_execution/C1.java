package distributed_parallel_execution;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class C1 extends BaseClass2 {


	@Test
	public void m1() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m1 method from c1", true);
	}

	@Test
	public void m2() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m2 method from c1", true);
	}

	@Test
	void m3() {
		try {
			Thread.sleep(2000);
		}catch(Exception e) {}
		Reporter.log("m3 method from c1", true);
	}
}

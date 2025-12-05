package testNG_Practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Grouping_Concepts {

	@Test(groups = "smoke")
	public void test1() {
		Reporter.log("this is smoke",true);
	}
	@Test(groups = "regression")
	public void test2() {
		Reporter.log("this is regression",true);
	}
	@Test(groups = "sanity")
	public void test3() {
		Reporter.log("this is sanity",true);
	}
	@Test(groups = {"smoke","sanity"})
	public void test4() {
		Reporter.log("this is smoke,sanity",true);
	}
	@Test(groups = { "smoke","regression"})
	public void test5() {
		Reporter.log("this is smoke,regression",true);
	}
	@Test(groups = "retesting")
	public void test6() {
		Reporter.log("this is retesting",true);
	}
	@Test(groups = "smoke")
	public void test7() {
		Reporter.log("this is smoke",true);
	}
	@Test(groups = {"smoke","retesting","smoke_retest"})
	public void test8() {
		Reporter.log("this is smoke,retesting",true);
	}
	
	@Test(groups = "smoke")
	public void test9() {
		Reporter.log("this is smoke",true);
	}
}

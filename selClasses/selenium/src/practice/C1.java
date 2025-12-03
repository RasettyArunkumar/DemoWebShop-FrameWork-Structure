package practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class C1  extends PracticeBaseClass{
	@Test(groups = "smoke")
public void m1() {
	Reporter.log("this is m1 method",true);
}
	@Test(groups = "regression")
public void m2() {
	Reporter.log("this is m2 method",true);
}
	@Test(groups = "regression")
public void m3() {
	Reporter.log("this is m3 method",true);
}
}

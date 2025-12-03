package practice;

import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class C2  extends PracticeBaseClass{

	@Test(groups = "smoke")
	
public void m4() {
	Reporter.log("this is m4 method",true);
}
	@Test(groups = "regression")
public void m5() {
	Reporter.log("this is m5 method",true);
}
	@Test(groups = "regression")
public void m6() {
	Reporter.log("this is m6 method",true);
}

}

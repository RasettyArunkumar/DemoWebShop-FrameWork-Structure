package practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class C3  extends PracticeBaseClass{

	@Test(groups = "smoke")
public void m7() {
	Reporter.log("this is m7 method",true);
}
	@Test(groups = {"smoke","regression"})
public void m8() {
	Reporter.log("this is m8 method",true);
}
	@Test(groups = "regression")
public void m9() {
	Reporter.log("this is m9 method",true);
}

}

package parallel_group_Execution;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class C3 extends BaseClass{
@Test(groups = {"smoke"})
void m7() {
	try {
		Thread.sleep(2000);
	}catch(Exception e) {}
	Reporter.log("m7 method from c3",true);
}
@Test(groups = {"Regression"})
void m8() {
	try {
		Thread.sleep(2000);
	}catch(Exception e) {}
	Reporter.log("m8 method from c3",true);
}
@Test(groups = {"Regression"})
void m9() {
	try {
		Thread.sleep(2000);
	}catch(Exception e) {}
	Reporter.log("m9 method from c3",true);
}
}

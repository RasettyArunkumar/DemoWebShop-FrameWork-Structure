package listners_suite_file;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class C3 extends BaseClass{
@Test
void m7() {
	Assert.fail();
	
	Reporter.log("m7 method from c3",true);
}
@Test(dependsOnMethods = "m7")
void m8() {

	Reporter.log("m8 method from c3",true);
}
@Test
void m9() {
	
	Reporter.log("m9 method from c3",true);
}
}

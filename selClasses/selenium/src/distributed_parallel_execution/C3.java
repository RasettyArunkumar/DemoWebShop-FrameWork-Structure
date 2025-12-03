package distributed_parallel_execution;

import org.testng.Reporter;
import org.testng.annotations.Test;

import parallel_group_Execution.BaseClass;

public class C3 extends BaseClass2{
@Test
void m7() {
	try {
		Thread.sleep(2000);
	}catch(Exception e) {}
	Reporter.log("m7 method from c3",true);
}
@Test
void m8() {
	try {
		Thread.sleep(2000);
	}catch(Exception e) {}
	Reporter.log("m8 method from c3",true);
}
@Test
void m9() {
	try {
		Thread.sleep(2000);
	}catch(Exception e) {}
	Reporter.log("m9 method from c3",true);
}
}

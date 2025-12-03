package iretryAnalyzer;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {
	@Test(retryAnalyzer = Retry.class)
	public void testMethod() {

		System.out.println("Excetion");
		Assert.fail();

	}
}

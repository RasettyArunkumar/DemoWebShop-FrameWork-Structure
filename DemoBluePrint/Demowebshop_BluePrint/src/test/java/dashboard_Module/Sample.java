package dashboard_Module;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClassUtility;

@Listeners(genericUtility.ListenersUtility.class)
public class Sample extends BaseClassUtility {

	@Test
	public void t1() {
		Assert.fail();
	}
}

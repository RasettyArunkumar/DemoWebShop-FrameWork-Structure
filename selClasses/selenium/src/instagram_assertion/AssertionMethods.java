package instagram_assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionMethods {
@Test
void asserts() {
Assert.assertEquals(1, 2);//false
Assert.assertNotEquals(1, 2);//pass
Assert.assertTrue(1==1);//pass
Assert.assertTrue(1==2);//fail
Assert.assertFalse(1==2);//pass
Assert.assertFalse(1==1);//fail
}
}

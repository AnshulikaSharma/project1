package TeastNg_Assersion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class hard_Assersion {
	@Test(priority=1)
void hardMethod() {
	//Assert.assertEquals(456,456)....it is passed when both values are same
Assert.assertEquals(123, 123);
}
@Test(priority=2)
//Assert.assertnotEquals(123,1234)it is pass when both values are not same.
	void hardMethod2() {
		Assert.assertNotEquals(123, 1234);
	}
@Test(priority=3)
//Assert.asserttrue(10<25)it is pass when given condition is true.
void hardMethod3() {
	Assert.assertTrue(true);
}
@Test(priority=4)
void hardMethod4() {
	Assert.assertFalse(false);
}
@Test(priority=5)
void hardMethod5() {
	//when want to show all test (method or condition) fail.
	Assert.fail();
}

}

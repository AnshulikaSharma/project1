package TeastNg_Assersion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assersion {
SoftAssert SA= new SoftAssert();
@Test(priority=1)
void Softmethod1() {
	SA.assertEquals(123, 123);
	// it will work when both given values are same.
}
@Test(priority=2)
void Softmethod2() {
	SA.assertAll();
}
//it work when all condition are true.
//* differece between hard assersion and soft assersion.
//1- hard assertion stop compiling the code if it is fail,on the other hand soft assersion execute compete the compiling after fail also.*/
}

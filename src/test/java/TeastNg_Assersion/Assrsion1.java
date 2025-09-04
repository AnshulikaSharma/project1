package TeastNg_Assersion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assrsion1 {
//type of Assertion
	/* Soft Assertion
	 * Hard Assertion
	 */
	@Test
	void test_title() {
		String exp= "My name is Anshulika";
		String act= "Anshulika";
		/*if(exp.equals(act)) {
			System.out.println("Test case pass");
		}
		else {
			System.out.println("Test case fail");
		}
	}*/
	Assert.assertEquals(exp, act);
	
	
	}}

package TeastNg_Assersion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assersion2 {
	@Test
	
void title() {
	String Ext= "hello Everyone";
	String act= "hello Everyone";
	if(Ext.equals(act)) {
		System.out.println("pass");
		Assert.assertTrue(true);
	}
	else {
		System.out.println("fail");
		Assert.assertTrue(false);
	}
}

}

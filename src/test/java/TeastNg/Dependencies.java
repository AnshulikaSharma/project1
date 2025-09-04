package TeastNg;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Dependencies {
	@Test(priority=1)
void D_method1() {
	System.out.println("SignUp");
}
	@Test(priority=2,dependsOnMethods= {"D_method1"})
void D_method2() {
	System.out.println("LogIn");
	Assert.assertTrue(false);
}
	@Test(priority=3,dependsOnMethods= {"D_method2"})
void D_method3() {
	System.out.println("Add To Cart");
}
	@Test(priority=4,dependsOnMethods= {"D_method1","D_method2"})
void D_method4() {
	System.out.println("LogOut");
	//if parent method will failed then child method is skip.
	//if any one method depends on two method and any one of them is failed then your child method is skip.
}
}

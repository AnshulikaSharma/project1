package TeastNg;

import org.testng.annotations.Test;

public class GroupingTNg {
	@Test(priority=1,groups={"Sanity"})
void signup() {
	System.out.println("I sign up");
}
	@Test(priority=2,groups= {"Sanity"})
void logIn() {
	System.out.println("Able to logIn");
}
	@Test(priority=3,groups= {"Regression"})
void AddToCart() {
	System.out.println("Add To Cart");
}
	@Test(priority=4,groups= {"Sanity"})
void logOut() {
	System.out.println("I Logout");
}
}

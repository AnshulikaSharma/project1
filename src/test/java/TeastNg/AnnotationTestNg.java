package TeastNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class AnnotationTestNg {
	@org.testng.annotations.BeforeTest
void BeforeTest() {
	System.out.println("Before Test");
}
	@org.testng.annotations.AfterTest
	void AfterTest() {
		System.out.println("After test");
		
	}
	@BeforeSuite
		void BeforeSuit() {
			System.out.println("Before Suit");
		}
	@AfterSuite
void AfterSuit() {
	System.out.println("After suit");
}
	@BeforeClass
void beforeClass() {
	System.out.println("Before Class");
}
	@AfterClass
void Afterclass() {
	System.out.println("Afterclass");
	
}
	@Test(priority=2)
void Test1() {
	System.out.println("test 1");
	
}
	@Test(priority=1)
	void Test2() {
		System.out.println("tset 2");
	}
	}



package TeastNg_Assersion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HardAssertionNew {
	WebDriver driver;
	@BeforeTest
	void setup() {
		driver= new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		}
	@Test
void logo() {
	WebElement logo=driver.findElement(By.xpath("//img[@class='loG']"));
	//boolean Pass= logo.isDisplayed();
	Assert.assertTrue(logo.isDisplayed());
	
}
}

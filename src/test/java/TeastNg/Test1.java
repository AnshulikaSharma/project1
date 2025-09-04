package TeastNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test1 {
	
		WebDriver driver;
		@Test(priority=1)
		void openapplication() {
			driver= new ChromeDriver();
			driver.get("https://www.facebook.com/");
		
		}
		@Test(priority=2)
		void login() {
			driver.findElement(By.xpath("//input[@id=\"email\"]")).sendKeys("Anshulika");
			
		driver.findElement(By.xpath("//input[@id=\"pass\"]")).sendKeys("123");
		driver.findElement(By.xpath("//button[@name=\"login\"]")).click();

	}
}


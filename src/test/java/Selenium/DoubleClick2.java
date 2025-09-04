package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DoubleClick2 {

	public static void main(String[] args) throws InterruptedException {
		// when you want to enter any other text in the place of Existing text.
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement field= driver.findElement(By.xpath("//input[@id='field1']"));
		field.clear();
		Thread.sleep(2000);
		
		

	}

}

package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Css_Selector {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().window().maximize();
		
		// Locate user Name with Tag and Id.
		driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		// Locate password with tag and Attribute.
		driver.findElement(By.cssSelector("input[name=password]")).sendKeys("secret_sauce");
		
		// Locate Login with Tag Class and Attribute.
		driver.findElement(By.cssSelector("input[id=login-button]")).click();
		

		

	}

}

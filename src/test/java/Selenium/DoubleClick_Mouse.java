package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick_Mouse {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
WebElement DoubleButton=driver.findElement(By.xpath("//button[text()='Copy Text']"));
Actions Act=new Actions(driver);
Thread.sleep(3000);
Act.doubleClick(DoubleButton).perform();


	
	}

}

package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver A= new ChromeDriver();
		A.manage().window().maximize();	
		A.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(2000);
        WebElement logo=A.findElement(By.xpath("//img[@class=\"fb_logo _agiv img\"]"));
		System.out.println(logo.isDisplayed());
	WebElement gender=A.findElement(By.xpath("//input[@value=\"2\"]"));
		System.out.println(gender.isSelected());
		gender.click();
		System.out.println(gender.isSelected());
		
		System.out.println(A.findElement(By.xpath("//input[@name=\"lastname\"]")).isEnabled());
		
		
	}

}

package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class x_pathLocater1 {

	public static void main(String[] args) throws InterruptedException {
	
WebDriver Driver= new ChromeDriver();
Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
Driver.manage().window().maximize();
Thread.sleep(2000);
	Driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Anshulika");
	Thread.sleep(2000);
	Driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("123");
	Thread.sleep(2000);
	Driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	
	
	}

}

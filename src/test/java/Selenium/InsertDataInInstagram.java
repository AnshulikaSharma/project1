package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InsertDataInInstagram {

	public static void main(String[] args) throws InterruptedException {
		WebDriver Insta= new ChromeDriver();
		Insta.get("https://www.instagram.com/");
		Insta.manage().window().maximize();
		Thread.sleep(2000);
		Insta.findElement(By.name("username")).sendKeys("Anshulika Sharma");
		Thread.sleep(2000);
		Insta.findElement(By.name("password")).sendKeys("A123456");
		Thread.sleep(3000);
		Insta.findElement(By.id("submit")).click();
		Thread.sleep(2000);
		

	}

}

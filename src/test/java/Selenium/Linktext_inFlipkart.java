package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linktext_inFlipkart {

	public static void main(String[] args) throws InterruptedException {
	WebDriver Flip= new ChromeDriver();
	Flip.get("https://www.flipkart.com/");
	Flip.manage().window().maximize();
	Thread.sleep(2000);
	Flip.findElement(By.linkText("Mobiles")).click();
	Thread.sleep(3000);
	Flip.findElement(By.partialLinkText("3X")).click();
	Thread.sleep(3000);
	//Flip.quit();
		
	}

}

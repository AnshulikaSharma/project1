package Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertMessage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		//for Normal alert
		driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
		Thread.sleep(2000);
		//driver.switchTo().alert().accept();
		//second method
		Alert myalert=driver.switchTo().alert();
		//System.out.println(myalert.getText());
		myalert.accept();
		//for confirmation Alert
		driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		// promt alert-Input box
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		Thread.sleep(3000);
		myalert.sendKeys("Welcome Anshulika");
		myalert.accept();
		
		

	}

}

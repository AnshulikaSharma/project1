package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTest_Selenium3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver Driver= new ChromeDriver();
Driver.get("https://www.amazon.in/");
Driver.manage().window().maximize();
Thread.sleep(2000);
// use of by linktext
Driver.findElement(By.linkText("MX Player")).click();
Thread.sleep(2000);
// use of Partially linktext
Driver.findElement(By.partialLinkText(" Series")).click();
Thread.sleep(2000);
Driver.quit();

	}

}

package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElement2Nopcommerce {

	public static void main(String[] args) throws InterruptedException {
		WebDriver nopcom=new ChromeDriver();
		nopcom.get("https://www.nopcommerce.com/");
		nopcom.manage().window().maximize();
		Thread.sleep(2000);
		List<WebElement>name= nopcom.findElements(By.xpath("//input[@name=\"Username\"]"));
		name.get(0).sendKeys("Anshu");
		Thread.sleep(2000);
		name.get(1).sendKeys("lika");
		Thread.sleep(3000);
		// do it later when test ng start

	}

}

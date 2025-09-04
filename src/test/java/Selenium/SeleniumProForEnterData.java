package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumProForEnterData {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.get("https://www.amazon.in/");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.name("field-keywords")).sendKeys("T-Shirt");
Thread.sleep(1000);
driver.findElement(By.id("nav-search-submit-button")).click();
	}

}

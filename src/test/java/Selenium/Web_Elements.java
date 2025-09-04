package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Web_Elements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.get("https://www.medimention.com/");
driver.manage().window().maximize();

List<WebElement>name=driver.findElements(By.xpath("//input[@name=\"name\"]"));

name.get(0).sendKeys("Mahir");
Thread.sleep(2000);
name.get(1).sendKeys("Ashu");


	}
	
	

}

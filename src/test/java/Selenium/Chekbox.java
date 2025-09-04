package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chekbox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
//driver.findElement(By.xpath("//input[@id='monday']")).click();// select single checkbox(option).
List<WebElement> Checkbox=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
for(int i=0;i<Checkbox.size();i++) {
	Checkbox.get(i).click();
}
	}

}

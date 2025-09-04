package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Uncheck_Checkbox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		//Select one checkboxx
		
		driver.findElement(By.xpath("//input[@id='sunday']")).click();
 List<WebElement>Checkbox=driver.findElements(By.xpath("//input[@class='form-check-input' and@type='checkbox']"));
 for(WebElement i:Checkbox) {
	 if(i.isSelected()==true) {
		 continue;
	 }
	 else {
		 i.click();
	 }
 }
	} 
	

}

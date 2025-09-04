package Selenium;

import java.awt.Checkbox;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox2 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		// select one only one option gender
		//driver.findElement(By.xpath("//input[@id='male']")).click();
		//List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input'and @type='radio']"));
		//for(int i=0;i<checkboxes.size();i++) {
			//checkboxes.get(i).click();
		//for(WebElement Checkbox:checkboxes) {
			//Checkbox.click();
		
		
		//  for selecting 1or 3 option.
		List<WebElement> checkboxes= driver.findElements(By.xpath("//input[@class='form-check-input'and @type='checkbox']"));
		for(int i=4;i<checkboxes.size();i++) {
	  checkboxes.get(i).click();
}

	}}



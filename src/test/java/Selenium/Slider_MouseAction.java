package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider_MouseAction {

	public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	Actions act= new Actions(driver);
	WebElement Slider=driver.findElement(By.xpath("//div[@id='slider-range']"));
	act.dragAndDropBy(Slider, 70,20).build().perform();
	

	}

}

package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://uncodemy.com/");
driver.manage().window().maximize();
// how to hover any element on the website.(with mouse)
Actions Act= new Actions(driver);
Act.moveToElement(driver.findElement(By.xpath("//span[@id='categoriesBtn']"))).build().perform();


	}

}

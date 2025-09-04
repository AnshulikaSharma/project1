package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelement_getCommand {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
driver.get("https://uncodemy.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
//driver.getTitle();
System.out.println(driver.getTitle());// used for return title of the page.
System.out.println(driver.getCurrentUrl());
//System.out.println(driver.getPageSource());// return the source code of the page
//System.out.println(driver.getWindowHandle());// used for return single browser data. 
// all command run Through TestNG
// We use GET method to open a  URL page or web browser.
	}

}

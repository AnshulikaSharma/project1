package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_Cammands {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.get("https://parabank.parasoft.com/parabank/");
driver.manage().window().maximize();
Thread.sleep(3000);
driver.close();// close all  browing pages. 
//driver.quit();// close only current webpage.

	}

}

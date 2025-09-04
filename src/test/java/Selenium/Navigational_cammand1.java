package Selenium;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigational_cammand1 {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
	// navigation.to used to reach out the particular URL.
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		//driver.navigate().to("https://www.nopcommerce.com/");
// 2 method
		URL myurl= new URL ("https://www.nopcommerce.com/");
		driver.navigate().to(myurl);
		// How to use URl and navigate.to.... Ask in Interview.

		//driver.navigate().to("https://www.nopcommerce.com/");
		driver.navigate().to("https://www.nopcommerce.com/en/get-started");
		System.out.println(driver.getCurrentUrl());
		
		Thread.sleep(3000);
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(3000);
		driver.navigate().forward();
		Thread.sleep(4000);
		driver.navigate().refresh();
		driver.quit();


	}

}

package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Practice2 {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions instaop= new ChromeOptions();
		instaop.addArguments("--headless=new");
		WebDriver driver= new ChromeDriver(instaop);
		driver.get("https://www.instagram.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
String Title= driver.getTitle();
System.out.println("Title");
if(Title.equals("Insta")) {
	System.out.println("Page Found");
}
else {
	System.out.println("page not found");
}
	}

}

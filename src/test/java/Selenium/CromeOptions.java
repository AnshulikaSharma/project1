package Selenium;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CromeOptions {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--headless=new");//command for not show chrome page
		WebDriver driver= new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
String tiltle= driver.getTitle();
if(tiltle.equals("Uncodemy")) {
	System.out.println("Test case is pass");
}
else {
		System.out.println("Test case is fail");
	
}
	}

}

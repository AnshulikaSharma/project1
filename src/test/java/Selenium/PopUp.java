package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		WebElement popup= driver.findElement(By.xpath("//div[@id='chat-container']"));
		Thread.sleep(9000);
		popup.findElement(By.xpath("//button[@id='close-chat']")).click();
		//System.out.println(popup.gett)
		driver.quit();
		
		
		

	}

}

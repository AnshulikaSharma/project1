package Selenium;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandle {

	public static void main(String[] args) throws InterruptedException {

WebDriver driver= new ChromeDriver();
	
driver.get("https://www.facebook.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.xpath("//a[text()='Instagram']")).click();
Set<String>windows= driver.getWindowHandles();
//Approach 1
List<String>windowlist= new ArrayList(windows);
String Parent= windowlist.get(0);
String Child= windowlist.get(1);
//Switch to parent window

driver.switchTo().window(Parent);
System.out.println(driver.getTitle());
Thread.sleep(3000);
// Switch to child window

driver.switchTo().window(Child);
System.out.println(driver.getTitle());
// When you have multiple window

for(String winID: windowlist) {
	String Title= driver.switchTo().window(winID).getTitle();
	if(Title.equals("https://www.facebook.com/")) {
		System.out.println(driver.getCurrentUrl());
	}
	
}

	}

}

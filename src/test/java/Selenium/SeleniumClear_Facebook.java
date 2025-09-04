package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumClear_Facebook {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
   WebDriver Anshu= new ChromeDriver();
  Anshu.get("https://www.facebook.com/");
  Anshu.manage().window().maximize();
  Thread.sleep(2000);
  WebElement name=Anshu.findElement(By.id("email"));
  name.sendKeys("Anshu12@gmail.com");
  WebElement pass= Anshu.findElement(By.id("pass"));
  pass.sendKeys("a2a2");
  Thread.sleep(3000);
  name.clear();
  pass.clear();
  Thread.sleep(2000);
  name.sendKeys("Dakshu@23gmail");
  pass.sendKeys("d123");
  Thread.sleep(3000);
  WebElement Enter= Anshu.findElement(By.name("login"));
  Enter.click();
  
	}

}

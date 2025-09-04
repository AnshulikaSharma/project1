package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v133.domsnapshot.model.TextBoxSnapshot;

public class SeleniumClearCammand {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
  WebDriver Driver=new ChromeDriver();
  Thread.sleep(2000);
  Driver.get("https://www.amazon.in/");
  Driver.manage().window().maximize();
  Thread.sleep(1000);
 WebElement Mybox= Driver.findElement(By.id("twotabsearchtextbox"));
 Mybox.sendKeys("Shirt");
 WebElement Searchbutton= Driver.findElement(By.id("nav-search-submit-button"));
 Searchbutton.click();
 WebElement Search2= Driver.findElement(By.id("twotabsearchtextbox"));
 Search2.clear();
 Search2.sendKeys("Live Plants");
	}

}

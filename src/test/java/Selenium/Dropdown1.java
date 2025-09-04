package Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class Dropdown1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver A=new ChromeDriver();
		A.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		A.get("https://testautomationpractice.blogspot.com/");
		A.manage().window().maximize();
		Thread.sleep(2000);
		WebElement dropdo=A.findElement(By.xpath("//select[@id='country']"));
		Select country=new Select(dropdo);
		Thread.sleep(2000);
		country.selectByValue("japan");
		Thread.sleep(2000);
					
		}

	}



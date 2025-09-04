package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleXPath1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver Driver=new ChromeDriver();
Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
Driver.manage().window().maximize();
Thread.sleep(3000);
Driver.findElement(By.xpath("//input[@name=\"username\" and @placeholder=\"Username\"]")).sendKeys("Admin");
Thread.sleep(2000);

 Driver.findElement(By.xpath("//input[@namee=\"password\" or @placeholder=\"Password\"]")).sendKeys("admin123");
 Thread.sleep(3000);
 Driver.findElement(By.xpath("//input[contains@type=\"submit\" ]")).click();
 Thread.sleep(4000);

}
}
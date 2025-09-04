package TeastNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HtmlFileConversion {
WebDriver driver;
@Test(priority=1)
void setup() {
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
}
@Test(priority=2)
void login() {
	
	driver.findElement(By.xpath("//input[@name='email']")).sendKeys("Anshulika");
driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("123");
driver.findElement(By.xpath("//button[@name='login']")).click();
}




}

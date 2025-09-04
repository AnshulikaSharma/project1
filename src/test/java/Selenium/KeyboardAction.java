package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardAction {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://text-compare.com/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Anshu");
	// control A(All)
	Actions act= new Actions(driver);
act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
Thread.sleep(2000);
//press control C(copy) key
act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
// press Tab
act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
//Control V(paste)
act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
	}

}

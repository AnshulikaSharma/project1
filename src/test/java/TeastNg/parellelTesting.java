package TeastNg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parellelTesting {
	WebDriver driver;
@BeforeClass
@Parameters({"browser1"})
	void Open(String browser) throws InterruptedException {
		//driver=new ChromeDriver();
	switch(browser) {
	case"Chrome":driver=new ChromeDriver();
	break;
	case"Edge":driver=new EdgeDriver();
	break;
	case"Firefox":driver=new FirefoxDriver();
	break;
	default:System.out.println("Invalid User");
	} 
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
	}
	@Test
	void logIn() {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@AfterClass
	void close() {
		driver.quit();
	}
	
}

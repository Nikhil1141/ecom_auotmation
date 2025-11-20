package projectPack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class logoutClass1 extends loginRegData {
	public static WebDriver driver;
	
	public void websiteOpen() {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium java\\selenium_webdriver\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	@Test
	public void TestCase1() throws InterruptedException {
		websiteOpen();
		login();
		logout();
		
		
		Thread.sleep(3000);
		driver.quit();
	}
	
	public void login() throws InterruptedException {
		driver.findElement(By.linkText("Log in")).click();
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		String aa = driver.findElement(By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']")).getText();
		Assert.assertEquals("Login was unsuccessful. Please correct the errors and try again.", aa);
		System.out.println(aa);
		String bb = driver.findElement(By.xpath("//li[text()='No customer account found']")).getText();
		Assert.assertEquals("No customer account found", bb);
		System.out.println(bb);
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("Email")).sendKeys(emaill);
		driver.findElement(By.id("Password")).sendKeys(passWord);
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
	}
	
	public void logout() {
		driver.findElement(By.linkText("Log out")).click();
	}
	
//	public void screenShot() {
//		File f = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		
//	}
}

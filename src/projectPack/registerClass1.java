package projectPack;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class registerClass1 extends loginRegData{
	public static WebDriver driver;
	
	public void websiteOpen() {
		System.setProperty("webdriver.chrome.driver", "D:\\selenium java\\selenium_webdriver\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	@Test
	public void TestCase1() throws InterruptedException, IOException {
		List<String[]> allUsers = RLData();  // ✅ Get all 50 people

        for (String[] user : allUsers) {

            String first = user[0];
            String last = user[1];
            String email = user[2];
            String pass = user[3];
            String cpass = user[4];

            System.out.println("Registering: " + email);

            websiteOpen();
            register(first, last, email, pass, cpass);
		
            driver.quit();
        }
//        Thread.sleep(3000);
	}
	public void register(String firstName, String lastName, String emaill,
            String passWord, String ConfirmPassword) throws InterruptedException {
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("register-button")).click();
		
		String fn = driver.findElement(By.xpath("//span[text()='First name is required.']")).getText();
		Assert.assertEquals("First name is required.", fn);
		System.out.println(fn);
		
		String ln = driver.findElement(By.xpath("//span[text()='Last name is required.']")).getText();
		Assert.assertEquals("Last name is required.", ln);
		System.out.println(ln);
		
		String em = driver.findElement(By.xpath("//span[text()='Email is required.']")).getText();
		Assert.assertEquals("Email is required.", em);
		System.out.println(em);
		
		String pa = driver.findElement(By.xpath("//span[@for='Password']")).getText();
		Assert.assertEquals("Password is required.", pa);
		System.out.println(pa);
		
		String cpa = driver.findElement(By.xpath("//span[@for='ConfirmPassword']")).getText();
		Assert.assertEquals("Password is required.", cpa);
		System.out.println(cpa);
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(firstName);
		driver.findElement(By.id("LastName")).sendKeys(lastName);
		driver.findElement(By.id("Email")).sendKeys(emaill);
		driver.findElement(By.id("Password")).sendKeys(passWord);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(ConfirmPassword);
		driver.findElement(By.id("register-button")).click();

		try {
			String arf = driver.findElement(By.xpath("//li[text()='The specified email already exists']")).getText();
			Assert.assertEquals("The specified email already exists", arf);
			System.out.println(arf);
		}
		catch(Exception e) {
			try {
				String ars = driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]")).getText();
				Assert.assertEquals("Your registration completed", ars);
				System.out.println(ars);
			}
			catch (Exception ex) {
		        System.out.println("Unexpected outcome: Neither success nor existing-email message found!");
		        Assert.fail("Neither 'email exists' nor 'registration completed' message appeared.");
		    }
		}
		
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
	}
	
	
//	public void screenShot() {
//		File f = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		
//	}
}

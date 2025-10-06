package ExcleR_Project;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import ExcleR_Project.PIM_module;
import ExcleR_Project.dropDowm;
import ExcleR_Project.login_page;
import ExcleR_Project.logout;
import ExcleR_Project.performance;

public class OrangeHRM_MainPage {

	WebDriver driver;
	@BeforeClass
	void setup() throws InterruptedException
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	
	@Test
	void testlogin() throws InterruptedException
	{
		login_page lp=new login_page(driver);
		lp.setUserName("Admin");
		lp.setPassword("admin123");
		lp.clickLogin();
		
		PIM_module pm=new PIM_module(driver);
		pm.clickPIM();
		Thread.sleep(2000);
		
		performance per=new performance(driver);
		per.clickPerformance();
		Thread.sleep(2000);
		
		dropDowm dpd=new dropDowm(driver);
		dpd.clickdropdownicon();
		Thread.sleep(2000);
		
		logout lgp=new logout(driver);
		lgp.clicklogout();
		
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}
	
	
	@AfterClass
	void tearDown()
	{
	driver.quit();	
	}


}

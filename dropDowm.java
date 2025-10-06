package ExcleR_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class dropDowm {

	WebDriver driver;
	
	 dropDowm(WebDriver driver)
	{
		this.driver=driver;
	}

	
	By drop_down_icon=By.xpath("//img[@class='oxd-userdropdown-img']");
	
	public void clickdropdownicon()
	{
		driver.findElement(drop_down_icon).click();
	}
	
}

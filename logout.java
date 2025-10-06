package ExcleR_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class logout {

WebDriver driver;
	
 logout(WebDriver driver)
	{
		this.driver=driver;
	}
	

By btn_logout_loc=By.xpath("//a[normalize-space()='Logout']");


public void clicklogout()
{
	driver.findElement(btn_logout_loc).click();
}



}

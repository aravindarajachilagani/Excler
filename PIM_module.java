package ExcleR_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIM_module {

WebDriver driver;
	
     PIM_module(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
    By btn_PIM_loc=By.xpath("//span[normalize-space()='PIM']");
    
    public void clickPIM()
	{
		driver.findElement(btn_PIM_loc).click();
	}
	
	
	
	
	
	
	
}

package ExcleR_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class performance {

WebDriver driver;
	
     performance(WebDriver driver)
	{
		this.driver=driver;
	}
	
    By bt_performance_loc=By.xpath("//span[normalize-space()='Performance']");
    
    public void clickPerformance()
	{
		driver.findElement(bt_performance_loc).click();
	}
    
    
    
    
    
    
}

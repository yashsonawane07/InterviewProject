package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePagePOM {
@FindBy(xpath="//ul[@id='MenusDashboard']//a[normalize-space(.)='Employee']") private WebElement lblEmployee;
	
	public HomePagePOM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void selectEmployee()
	{
		lblEmployee.click();
	}
	
	

}

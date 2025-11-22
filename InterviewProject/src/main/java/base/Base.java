package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Base {
	
	  public static WebDriver driver;

	    public void init(String url) {
	    	ChromeOptions options = new ChromeOptions();

	    	Map<String, Object> prefs = new HashMap<>();
	    	prefs.put("credentials_enable_service", false);
	    	prefs.put("profile.password_manager_enabled", false);

	    	options.setExperimentalOption("prefs", prefs);

	    	// Prevent automation detection
	    	options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
	    	options.addArguments("--disable-blink-features=AutomationControlled");

	    	// Disable password save popup
	    	options.addArguments("--disable-save-password-bubble");
	        driver = new ChromeDriver(options);
	        driver.manage().window().maximize();
	        driver.get(url);

	    }

}

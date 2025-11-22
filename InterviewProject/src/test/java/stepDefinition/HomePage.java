package stepDefinition;

import base.Base;
import io.cucumber.java.en.Given;
import pageObjects.HomePagePOM;

public class HomePage extends Base {
	
	HomePagePOM homePage;
	public HomePage() {
		homePage=new HomePagePOM(driver);
	}

	@Given("User launch {string} site")
	public void user_launch_site(String url) {
	  init(url);
	}


	@Given("User Clicks on {string} on Jala Academy home page")
	public void user_clicks_on_on_jala_academy_home_page(String string) {
		homePage.selectEmployee();
	}

}

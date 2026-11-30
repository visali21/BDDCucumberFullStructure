package org.step;

import org.pages.LoginPage;
import org.utils.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step {
	
	LoginPage loginP;

	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
	    
		loginP=new LoginPage(DriverFactory.getDriver());
		loginP.openURL();
		
	}
	@When("user enters valid {string} and {string}")
	public void user_enters_valid_and(String userName, String password) {
	    
		loginP.enterUserName(userName);
		loginP.enterPassword(password);
		loginP.clickLogin();
	}
	@Then("user click login and validate login sucessful")
	public void user_click_login_and_validate_login_sucessful() {
	 
		
	}
}

package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;
	
	By userId=By.name("username");
	By pwd=By.name("password");
	
	
	
	By login_Button=By.xpath("//button[@type='submit']");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void openURL() {
		driver.get("https://vb-bank-demo.vercel.app/login");
	}
	
	public void enterUserName(String user) {
		driver.findElement(userId).sendKeys(user);
	}
	
	public void enterPassword(String user) {
		driver.findElement(pwd).sendKeys(user);
	}
	
	public void clickLogin() {
		driver.findElement(login_Button).click();
	}

}

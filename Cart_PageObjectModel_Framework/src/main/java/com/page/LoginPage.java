package com.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;//class variable
	public LoginPage(WebDriver driver)//local variable
	{
		this.driver=driver;
	}
	
	//Locators
	
	By usernametxt = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input");
	By passwordtxt = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input");
	By LoginBtntxt = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");
	
	//Action method
	
	public void setUsername(String user) {
		
		driver.findElement(usernametxt).sendKeys(user);
		
	}
	
	public void setPassword(String Password) {
		
		driver.findElement(passwordtxt).sendKeys(Password);
	}
	
	public void clickLogin() {
		driver.findElement(LoginBtntxt).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}

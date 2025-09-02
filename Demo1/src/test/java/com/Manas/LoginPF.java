package com.Manas;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginPF {
	
	WebDriver driver;
	
	@FindBy(id = "username") WebElement username;
	@FindBy(id= "password") WebElement password;
	@FindBy(id = "submit") WebElement LoginButton;
	
	@BeforeTest
	void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		PageFactory.initElements(driver, this);
		
	}
	@Test
	void LoginP(){
		
		username.sendKeys("student");
		password.sendKeys("Password123");
		LoginButton.click();
	}
	
	

}

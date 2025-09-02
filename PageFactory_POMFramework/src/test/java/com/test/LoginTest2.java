package com.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//import com.page.LoginPage;
import com.page.LoginPage2;

public class LoginTest2 {

	WebDriver driver;
	
	@BeforeClass
	
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.manage().window().maximize();
	}
	@Test
	void testLogin() {
		
		LoginPage2 lp = new LoginPage2(driver);
		lp.txtUsername("Admin");
		lp.txtPassword("admin123");
		lp.LoginBtn();
		
		
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
		
	}
	/*
	 * @AfterClass void tearDown() { driver.quit(); }
	 */
}

package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Base {
	
	WebDriver driver;
	@BeforeTest
	void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		driver.manage().window().maximize();
	
	}
	@Test
	void click() {
		driver.findElement(By.xpath("//*[@id=\"page-wrapper\"]/div[2]/div/nav/a[2]")).click();
	}

}

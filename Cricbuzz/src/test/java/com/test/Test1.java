package com.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Test1 {

    WebDriver driver;

    @Test
    public void setup() {
        // Automatically set up ChromeDriver
      

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.cricbuzz.com/");

        System.out.println("Cricbuzz opened successfully!");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}

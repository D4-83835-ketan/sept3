package com.abc;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo {

	public static void main(String[] args) throws AWTException, IOException {


		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//driver.findElement(By.name("search")).sendKeys("HP");
		
		
		Robot robot = new Robot();
		//robot.keyPress(KeyEvent.VK_ENTER);
		//robot.keyRelease(KeyEvent.VK_ENTER);
		
		/*
		 * Rectangle rect = new Rectangle(25,50,1000,300); BufferedImage SrcImage =
		 * robot.createScreenCapture(rect);
		 * 
		 * ImageIO.write(SrcImage,"PNG",new
		 * File("D:\\Selenium\\Robot\\Sc\\Robot1.png"));
		 */
		
		/*
		 * Dimension d = Toolkit.getDefaultToolkit().getScreenSize(); Rectangle rect =
		 * new Rectangle(d);
		 * 
		 * BufferedImage srcFile = robot.createScreenCapture(rect);
		 * ImageIO.write(srcFile, "PNG", new
		 * File("D:\\Selenium\\Robot\\Sc\\Robot2.png"));
		 */
		String path = System.getProperty("user.dir")+"\\Sc\\robot2.png";
		StringSelection stringSelection = new StringSelection(path);
		
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		
		
		/* driver.findElement(By.id("file-upload")).click(); */
		
		Actions actions = new Actions(driver);
		WebElement chooseFileButton = driver.findElement(By.id("file-upload"));
		actions.moveToElement(chooseFileButton).click().build().perform();
		
		robot.delay(2000);
		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		driver.findElement(By.id("file-submit")).click();
		
	}

}
package com.actiondemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class ActionDemo {
	
	WebDriver driver;
	String url = ("https://www.nopcommerce.com/en");

	@BeforeTest
	public void SetUp() {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void RadioButton() throws InterruptedException {
		
		WebElement ele = driver.findElement(By.xpath("//span[normalize-space()='Support & services']"));
		Actions act = new Actions(driver);
		act.moveToElement(ele).build().perform();
		
		List<WebElement> list = driver.findElements(By.tagName("a"));
		System.out.println("Number of links: " + list.size());
		
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getText());
		}
		
		WebElement ele2 = driver.findElement(By.xpath("//span[normalize-space()='Training']"));
		ele2.click();
	
		System.out.println("Current Url " + driver.getCurrentUrl());
		
		List<WebElement> img = driver.findElements(By.tagName("img"));
		System.out.println("Number of images: " + img.size());
		
		for(int i = 0; i < img.size(); i++) {
			System.out.println(img.get(i).getAttribute("src"));
		}
		
		driver.quit();
	}
}
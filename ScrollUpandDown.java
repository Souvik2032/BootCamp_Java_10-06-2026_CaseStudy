package com.scrollUpDown;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScrollUpandDown {
	 WebDriver driver;

	    @BeforeTest
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @Test(priority = 1)
	    public void site1() throws InterruptedException {
	        driver.navigate().to("https://www.easycalculation.com/index.php");

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,8000)");
	        Thread.sleep(3000);

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4000)");
	    }

	    @Test(priority = 2)
	    public void site2() throws InterruptedException {
	        driver.navigate().to("https://www.makemytrip.com/");

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,8000)");
	        Thread.sleep(3000);

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4000)");
	    }

	    @Test(priority = 3)
	    public void site3() throws InterruptedException {
	        driver.navigate().to("https://www.oracle.com/in/");

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,8000)");
	        Thread.sleep(3000);

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4000)");
	    }

	    @Test(priority = 4)
	    public void site4() throws InterruptedException {
	        driver.navigate().to("https://www.skyscanner.co.in/");

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,8000)");
	        Thread.sleep(3000);

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4000)");
	    }

	    @Test(priority = 5)
	    public void site5() throws InterruptedException {
	        driver.navigate().to("https://www.spicejet.com/");

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,8000)");
	        Thread.sleep(3000);

	        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4000)");
	    }

	    @AfterTest
	    public void tearDown() {
	        driver.quit();
	    }
	}


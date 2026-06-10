package com.ActionDemo;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollUpDown {
	WebDriver driver;
	String url = ("https://www.easycalculation.com/");

	@Test
	public void SetUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
		((JavascriptExecutor) driver).executeScript("scroll(0,8000)");
		Thread.sleep(6000);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4000)", " ");
	}
	
	
}

//Count number of radio buttons and print.
package com.testDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RadioButtonClick {
	WebDriver driver;
	String url = ("https://www.spicejet.com/");

	@BeforeTest
	public void SetUp() {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void ExploreRadioButton() {
		driver.findElement(By.xpath("//div[contains(text(),'Family & Friends')]")).click();
	}
	
	
}


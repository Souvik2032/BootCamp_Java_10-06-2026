//Write a program using Selenium WebDriver , perform operations using actions. Also count and print number of links present in download page.
package com.ActionDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionDemoSelenium {

	WebDriver driver;
	String url = ("https://www.easycalculation.com/");

	@BeforeTest
	public void SetUp() {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void ExploreRadioButton() throws InterruptedException {
		WebElement ele= driver.findElement(By.xpath("//a[@href='#']"));
		Actions act= new Actions(driver);
		act.moveToElement(ele).build().perform();
		
		List<WebElement> list= driver.findElements(By.tagName("a"));
		System.out.println("Number of links: "+list.size());
		
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i).getText());
			
		}
		Thread.sleep(3000);
		
		WebElement ele2=driver.findElement(By.xpath("//a[normalize-space()='Download']"));
		ele2.click();
		
		System.out.println("Current Url "+driver.getCurrentUrl());
		driver.quit();
		
		
	}
}

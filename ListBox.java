//Write a program using Selenium WebDriver ,Count number of items from ListBox in test automation practice application . And print items listed in drop-down box(Use TestNG framework)
package com.testboxDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;

public class ListBox {

	WebDriver driver;
	String url = ("https://testautomationpractice.blogspot.com/");

	@BeforeTest
	public void SetUp() {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void DropDownList() throws InterruptedException {
		WebElement CountryDropdown=driver.findElement(By.id("country"));
		Select country_list=new Select(CountryDropdown);
		
		country_list.selectByIndex(3);
		Thread.sleep(3000);
		country_list.selectByVisibleText("India");
		
		WebElement option=country_list.getFirstSelectedOption();
		String CountryIndex=option.getText();
		System.out.println(CountryIndex);
		
		List<WebElement> CList=country_list.getOptions();
		int total=CList.size();
		System.out.println("Total countries in list "+total);
		
		for(WebElement ele: CList) {
			String Cname=ele.getText();
			System.out.println("These are the countries " +Cname);
		}
		
	}

}

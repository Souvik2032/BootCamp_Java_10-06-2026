package com.PracticeMultipleFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultipleFrames {

    WebDriver driver = new ChromeDriver();


    @Test
    public void Exception() throws InterruptedException {
    	
        driver.navigate().to("file:///C:/Users/Souvik.Layek/Downloads/iframe.html");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        int totalNoOfFrames = driver.findElements(By.tagName("iframe")).size();
        System.out.println("Number of Frames: " + totalNoOfFrames);

        driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
        driver.findElement(By.id("log_email")).sendKeys("9234730488");
        driver.findElement(By.id("log_password")).sendKeys("Qwerty8458@");
        driver.findElement(By.xpath("//input[contains(@name,'log_submit')]")).click();
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        driver.navigate().to("https://www.selenium.dev/");
        driver.findElement(By.xpath("//*[@id='main_navbar']/ul/li[3]/a/span")).click();
        String title1 = driver.getTitle();
        System.out.println("Selenium Page Title: " + title1);

        driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();
        String title2 = driver.getTitle();
        System.out.println("Practice Test Page Title: " + title2);

        driver.quit();
    }
}
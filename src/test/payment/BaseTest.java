package com.payment;
import java.io.File;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
public class BaseTest {
 protected WebDriver driver;
 @BeforeMethod public void openBrowser(){driver=new ChromeDriver();driver.manage().window().maximize();File page=new File("src/main/resources/payment.html");driver.get(page.getAbsolutePath());}
 @AfterMethod public void closeBrowser(){if(driver!=null){driver.quit();}}
}
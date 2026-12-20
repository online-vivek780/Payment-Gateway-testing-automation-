package com.payment;
import org.openqa.selenium.By;import org.testng.Assert;import org.testng.annotations.Test;
public class ClickTest extends BaseTest {
 @Test public void clickCardAndUpi(){driver.findElement(By.id("cardOption")).click();Assert.assertTrue(driver.findElement(By.id("cardFields")).isDisplayed());driver.findElement(By.id("upiOption")).click();Assert.assertTrue(driver.findElement(By.id("upiFields")).isDisplayed());}
}
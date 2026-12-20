package com.payment;
import org.openqa.selenium.By;import org.testng.Assert;import org.testng.annotations.Test;
public class CheckboxTest extends BaseTest {
 @Test public void checkboxCanBeSelected(){driver.findElement(By.id("terms")).click();Assert.assertTrue(driver.findElement(By.id("terms")).isSelected());}
 @Test public void termsAreRequired(){driver.findElement(By.id("upiOption")).click();driver.findElement(By.id("upiId")).sendKeys("demo@upi");driver.findElement(By.id("payButton")).click();Assert.assertEquals(driver.findElement(By.id("message")).getText(),"Please accept the terms");}
}
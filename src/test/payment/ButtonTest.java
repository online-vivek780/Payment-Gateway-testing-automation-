package com.payment;
import org.openqa.selenium.By;import org.testng.Assert;import org.testng.annotations.Test;
public class ButtonTest extends BaseTest {
 @Test public void payButtonValidation(){driver.findElement(By.id("payButton")).click();Assert.assertEquals(driver.findElement(By.id("message")).getText(),"Please select a payment method");}
 @Test public void resetButtonWorks(){driver.findElement(By.id("cardOption")).click();driver.findElement(By.id("cardName")).sendKeys("Demo");driver.findElement(By.id("resetButton")).click();Assert.assertEquals(driver.findElement(By.id("cardName")).getAttribute("value"),"");}
}
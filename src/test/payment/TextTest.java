package com.payment;
import org.openqa.selenium.By;import org.testng.Assert;import org.testng.annotations.Test;
public class TextTest extends BaseTest {
 @Test public void enterCardText(){driver.findElement(By.id("cardOption")).click();driver.findElement(By.id("cardName")).sendKeys("Demo User");driver.findElement(By.id("cardNumber")).sendKeys("4111111111111111");Assert.assertEquals(driver.findElement(By.id("cardName")).getAttribute("value"),"Demo User");}
 @Test public void enterUpiText(){driver.findElement(By.id("upiOption")).click();driver.findElement(By.id("upiId")).sendKeys("demo@upi");Assert.assertEquals(driver.findElement(By.id("upiId")).getAttribute("value"),"demo@upi");}
}
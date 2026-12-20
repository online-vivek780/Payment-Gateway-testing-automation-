package com.payment;
import org.openqa.selenium.By;import org.openqa.selenium.Keys;import org.testng.Assert;import org.testng.annotations.Test;
public class KeysTest extends BaseTest {
 @Test public void useKeyboardKeys(){driver.findElement(By.id("cardOption")).click();driver.findElement(By.id("cardName")).sendKeys("Old Name");driver.findElement(By.id("cardName")).sendKeys(Keys.CONTROL,"a");driver.findElement(By.id("cardName")).sendKeys("Demo User");driver.findElement(By.id("cardName")).sendKeys(Keys.TAB);Assert.assertEquals(driver.findElement(By.id("cardName")).getAttribute("value"),"Demo User");}
}
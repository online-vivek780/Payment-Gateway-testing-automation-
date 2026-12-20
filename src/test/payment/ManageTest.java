package com.payment;
import org.openqa.selenium.Dimension;import org.testng.Assert;import org.testng.annotations.Test;
public class ManageTest extends BaseTest {
 @Test public void manageWindowAndCookies(){driver.manage().window().maximize();Assert.assertTrue(driver.manage().window().getSize().getWidth()>0);driver.manage().window().setSize(new Dimension(1000,700));Assert.assertEquals(driver.manage().window().getSize().getWidth(),1000);driver.manage().deleteAllCookies();Assert.assertEquals(driver.manage().getCookies().size(),0);}
}
package com.payment;
import java.io.File;import org.testng.Assert;import org.testng.annotations.Test;
public class NavigationTest extends BaseTest {
 @Test public void browserNavigation(){File help=new File("src/main/resources/help.html");driver.navigate().to(help.getAbsolutePath());Assert.assertTrue(driver.getTitle().contains("Payment Help"));driver.navigate().back();Assert.assertTrue(driver.getTitle().contains("Demo Payment Gateway"));driver.navigate().forward();Assert.assertTrue(driver.getTitle().contains("Payment Help"));driver.navigate().refresh();Assert.assertTrue(driver.getTitle().contains("Payment Help"));}
}
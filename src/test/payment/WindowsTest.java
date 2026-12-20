package com.payment;
import java.util.Set;import org.openqa.selenium.By;import org.openqa.selenium.WindowType;import org.testng.Assert;import org.testng.annotations.Test;
public class WindowsTest extends BaseTest {
 @Test public void switchBetweenWindows(){String parent=driver.getWindowHandle();driver.findElement(By.id("helpLink")).click();Set<String> windows=driver.getWindowHandles();Assert.assertEquals(windows.size(),2);for(String win:windows){if(!win.equals(parent)){driver.switchTo().window(win);Assert.assertTrue(driver.getTitle().contains("Payment Help"));}}driver.close();driver.switchTo().window(parent);Assert.assertTrue(driver.getTitle().contains("Demo Payment Gateway"));}
 @Test public void openNewTab(){String parent=driver.getWindowHandle();driver.switchTo().newWindow(WindowType.TAB);driver.get(new java.io.File("src/main/resources/help.html").getAbsolutePath());Assert.assertTrue(driver.getTitle().contains("Payment Help"));driver.close();driver.switchTo().window(parent);}
}
package testclasess;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageclasses.FormAuthenticationPage;
import pageclasses.SecureAreaPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FormAuthenticationTest {
	
	@Test
 public void verifySuccessfullLogin() {
		
	 WebDriver driver = new ChromeDriver();
	 driver.get("https://the-internet.herokuapp.com/");
	 driver.findElement(By.linkText("Form Authentication")).click();
	 
	 FormAuthenticationPage formAuthPage = new FormAuthenticationPage(driver);
	 formAuthPage.enterUsername("tomsmith");
     formAuthPage.enterPassword("SuperSecretPassword!");
	 formAuthPage.loginbutton(); 
	 
	 SecureAreaPage secureAreaPageObj = new SecureAreaPage();
	 String message = secureAreaPageObj.getSecureAreaMessage();
	 Assert.assertEquals(message, "Welcome to the Secure Area. When you are done click logout below.");
     
	 driver.quit();
	}
}

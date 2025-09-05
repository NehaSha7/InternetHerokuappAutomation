package pageclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage {

	public void SecureAreaPage(WebDriver driver) {
    this.driver = driver;

 }

	WebDriver driver;

	public String getSecureAreaMessage() {
		return driver.findElement(By.tagName("h4")).getText();
		
	}
 }
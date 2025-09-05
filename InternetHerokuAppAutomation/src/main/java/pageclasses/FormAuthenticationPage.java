package pageclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FormAuthenticationPage {

	public FormAuthenticationPage(WebDriver driver) {
		this.driver = driver;
	}

	WebDriver driver;
	By username_id = By.id("username");
	By password_id = By.id("password");
	By loginButton_xpath = By.xpath("//button[@type='submit']");

	public void enterUsername(String username) {
		WebElement usernameEle = driver.findElement(username_id);
		usernameEle.sendKeys(username);
	}

	public void enterPassword(String password) {
		WebElement passwordEle = driver.findElement(password_id);
		passwordEle.sendKeys(password);
	}

	public void loginbutton() {
		WebElement loginButtonEle = driver.findElement(loginButton_xpath);
		loginButtonEle.click();
	}

	public void loginPage(String username, String password) {
		WebElement usernameEle = driver.findElement(username_id);
		usernameEle.sendKeys(username);

		WebElement passwordEle = driver.findElement(password_id);
		passwordEle.sendKeys(password);

		WebElement loginButtonEle = driver.findElement(loginButton_xpath);
		loginButtonEle.click();
	}
}

package homepage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class RegisterPage extends BasePage {

	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id = "name")
	WebElement name;
	@FindBy(id = "email")
	WebElement email;
	@FindBy(id = "password")
	WebElement password;
	@FindBy(id = "about")
	WebElement about;
	@FindBy(id = "registerBtn")
	WebElement registerBtn;

	public void registerUser(String n, String e, String p, String a) {
		name.sendKeys(n);
		email.sendKeys(e);
		password.sendKeys(p);
		about.sendKeys(a);
		registerBtn.submit();
	}

}

package homepage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class LoginPage extends BasePage {
	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "email")
	WebElement email;
	@FindBy(id = "password")
	WebElement password;
	@FindBy(xpath = "//label[normalize-space()='Remember me']")
	WebElement checkbox;
	@FindBy(xpath = "//button[normalize-space()='Sign In']")
	WebElement signinBtn;

	public void login(String e, String p) {
		email.clear();
		email.sendKeys(e);
		password.clear();
		password.sendKeys(p);
		checkbox.click();
		signinBtn.click();
	}
	
	public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("https://qpos.qtecsolution.com/admin");
    }
}

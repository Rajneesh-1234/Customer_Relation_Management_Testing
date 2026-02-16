package profile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class UpdateProfile extends BasePage{

	public UpdateProfile(WebDriver driver) {
		super(driver);
	}
	@FindBy(id = "fullName")private WebElement fullName;
	@FindBy(id = "email")private WebElement email;
	@FindBy(id = "thumbnailPreview")private WebElement profile;
	@FindBy(id = "password")private WebElement password;
	@FindBy(id = "new_password")private WebElement new_password;
	@FindBy(id = "confirmPassword")private WebElement confirm_password;
	@FindBy(xpath = "//button[normalize-space()='Update']")private WebElement update_profile;
	
	public void updateProfile(String fname,String e,String path,String pass,String new_pass,String c_pass) {
		fullName.clear();
		email.clear();
		profile.clear();
		password.clear();
		new_password.clear();
		confirm_password.clear();
		fullName.sendKeys(fname);
		email.sendKeys(e);
		profile.sendKeys(path);
		password.sendKeys(pass);
		new_password.sendKeys(new_pass);
		confirm_password.sendKeys(c_pass);
	}
	public void isUpdateProfile() {
		
	}
	
}

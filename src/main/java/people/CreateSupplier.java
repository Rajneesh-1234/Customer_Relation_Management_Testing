package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class CreateSupplier extends BasePage{

	public CreateSupplier(WebDriver driver) {
		super(driver);
	}
	@FindBy(name="name")private WebElement name;
	@FindBy(name="phone")private WebElement phone;
	@FindBy(name="address")private WebElement address;
	@FindBy(xpath = "//button[normalize-space()='Create']")private WebElement create_button;
	
	public void createSupplier(String n, String p,String a) {
		name.clear();
		phone.clear();
		address.clear();
		name.sendKeys(n);
		phone.sendKeys(p);
		address.sendKeys(a);
		create_button.submit();
	}
}

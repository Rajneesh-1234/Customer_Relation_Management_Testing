package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class EditCustomer extends BasePage{

	public EditCustomer(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//tbody/tr[1]/td[6]/div[1]/button[2]")
	private WebElement dropdown_btn;
	@FindBy(xpath = "//div[@class='dropdown-menu show']//a[@class='dropdown-item'][normalize-space()='Edit']")private WebElement edit_btn;
	@FindBy(name="name")private WebElement name;
	@FindBy(name="phone")private WebElement phone;
	@FindBy(name="address")private WebElement address;
	@FindBy(xpath = "//button[normalize-space()='Update']")private WebElement update_button;
	public void editCustomer(String n, String p,String a) {
		dropdown_btn.click();
		edit_btn.click();
		name.clear();
		phone.clear();
		address.clear();
		name.sendKeys(n);
		phone.sendKeys(p);
		address.sendKeys(a);
		update_button.submit();
	}
}

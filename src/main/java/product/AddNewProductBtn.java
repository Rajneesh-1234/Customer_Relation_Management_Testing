package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class AddNewProductBtn extends BasePage{

	public AddNewProductBtn(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//a[normalize-space()='Add New']")private WebElement add_new_button;
	public void addNewButton() {
		add_new_button.click();
	}
}

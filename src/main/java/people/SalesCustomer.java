package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class SalesCustomer extends BasePage{

	public SalesCustomer(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//tbody/tr[1]/td[6]/div[1]/button[2]")
	private WebElement dropdown_btn;
	@FindBy(xpath = "//div[@class='dropdown-menu show']//a[@class='dropdown-item'][normalize-space()='Sales']")private WebElement sales_button;
	public void salesCustomer() {
		dropdown_btn.click();
		sales_button.click();
	}
}

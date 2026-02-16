package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import alerts.AlertUtil;
import base.BasePage;
import base.DriverFactory;
import utils.WaitUtils;

public class DeleteSupplier extends BasePage {

	public DeleteSupplier(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//tbody/tr[1]/td[6]/div[1]/button[2]")
	private WebElement dropdown_btn;
	@FindBy(xpath = "//div[@class='dropdown-menu show']//button[@type='submit'][normalize-space()='Delete']")
	private WebElement delete_button;
	
	public void deleteSupplier() {
		dropdown_btn.click();
		delete_button.click();
		WaitUtils.getWait(DriverFactory.getDriver());
		AlertUtil.acceptAlert();
	}
}

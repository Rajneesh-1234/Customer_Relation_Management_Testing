package prodreports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewInventory extends BasePage{

	public ViewInventory(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Inventory']")private WebElement view_inventory;
	public void viewInventory() {
		 WebDriverWait wait=WaitUtils.getWait(DriverFactory.getDriver());
		 wait.until(ExpectedConditions.elementToBeClickable(view_inventory));
		view_inventory.click();
	}

}

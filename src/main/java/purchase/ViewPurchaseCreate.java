package purchase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import base.BasePage;
public class ViewPurchaseCreate extends BasePage{
	public ViewPurchaseCreate(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Purchase Create']")private WebElement view_purchasecreate;
	public void viewPurchaseCreate() {
		view_purchasecreate.click();
	}
}

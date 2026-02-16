package sale;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewSaleList extends BasePage{

	public ViewSaleList(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Sale List']")private WebElement view_salelist;
	public void viewSaleList() {
		WebDriverWait wait=WaitUtils.getWait(DriverFactory.getDriver());
		wait.until(ExpectedConditions.elementToBeClickable(view_salelist));
		view_salelist.click();
	}

}

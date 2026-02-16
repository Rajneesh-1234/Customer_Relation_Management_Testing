package pos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewPos extends BasePage{

	public ViewPos(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='POS']")private WebElement view_pos;
	public void viewPos() {
		view_pos.click();
	}
	public boolean isOpenViewPos() {
		 return driver.getCurrentUrl().contains("https://qpos.qtecsolution.com/admin/cart");
	}
}

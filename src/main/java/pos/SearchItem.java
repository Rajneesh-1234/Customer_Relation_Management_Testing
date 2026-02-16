package pos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;
public class SearchItem extends BasePage{
	public SearchItem(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//input[@placeholder='Enter Product Name']")private WebElement product_name;
	public void searchItem(String item) {
		product_name.sendKeys(item);
	}

}

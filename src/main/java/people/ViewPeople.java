package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewPeople extends BasePage{

	public ViewPeople(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='People']")private WebElement view_people;
	public void viewPeople() {
		view_people.click();
	}

}

package dashboard;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class DashboardPage extends BasePage {

	@FindBy(xpath = "//h1[contains(text(),'Dashboard')]")
	private WebElement dashboardTitle;

	@FindBy(xpath = "//canvas")
	private List<WebElement> charts;

	@FindBy(xpath = "//a")
	private List<WebElement> links;

	@FindBy(xpath = "//button")
	private List<WebElement> buttons;

	@FindBy(xpath = "//aside//a")
	private List<WebElement> sidebarMenus;

	public DashboardPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public boolean dashboardVisible() {
		return dashboardTitle.isDisplayed();
	}

	public int chartCount() {
		return charts.size();
	}

	public int linkCount() {
		return links.size();
	}

	public int buttonCount() {
		return buttons.size();
	}

	public int sidebarMenuCount() {
		return sidebarMenus.size();
	}
}

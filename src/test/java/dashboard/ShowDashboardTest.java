package dashboard;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class ShowDashboardTest extends BaseTest{
	private ShowDashboard dashboard;
	@BeforeClass
	public void initPages() {
		dashboard = new ShowDashboard(DriverFactory.getDriver());
	}

	@Test(description = "show dashboard test")
	public void testShowDashboard() {
		dashboard.showDashboard();
	}
}

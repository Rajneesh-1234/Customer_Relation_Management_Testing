package dashboard;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class DashboardTest extends BaseTest {
	private DashboardPage dashboard;
	@BeforeClass
	public void initPages() {
		dashboard = new DashboardPage(DriverFactory.getDriver());
	}
	@Test
	public void verifyDashboardLoaded() {
		Assert.assertTrue(dashboard.dashboardVisible());
	}

	@Test
	public void verifyCharts() {
		Assert.assertTrue(dashboard.chartCount() > 0);
	}

	@Test
	public void verifyLinks() {
		Assert.assertTrue(dashboard.linkCount() > 0);
	}

	@Test
	public void verifyButtons() {
		Assert.assertTrue(dashboard.buttonCount() > 0);
	}

	@Test
	public void verifySidebarMenus() {
		Assert.assertTrue(dashboard.sidebarMenuCount() > 0);
	}
}

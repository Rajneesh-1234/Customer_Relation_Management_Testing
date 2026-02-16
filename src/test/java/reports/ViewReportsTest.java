package reports;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import prodreports.ViewReports;
import purchase.ViewPurchase;
import utils.WaitUtils;

public class ViewReportsTest extends BaseTest{
	private ViewReports viewReports;
	@BeforeClass
	public void initPages() {
		viewReports= new ViewReports(DriverFactory.getDriver());
	}
	
	@Test(description = "view reports test here")
	public void testReports() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewReports.viewReports();
		System.out.println("ViewReports: True");
	}
}

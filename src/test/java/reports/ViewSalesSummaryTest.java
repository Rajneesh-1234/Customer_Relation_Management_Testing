package reports;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import prodreports.ViewReports;
import prodreports.ViewSalesSummary;
import utils.WaitUtils;

public class ViewSalesSummaryTest extends BaseTest{
	private ViewSalesSummary viewSalesSummary;
	@BeforeClass
	public void initPages() {
		viewSalesSummary= new ViewSalesSummary(DriverFactory.getDriver());
	}
	
	@Test(description = "view sales summary test here")
	public void testSalesSummary() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewSalesSummary.viewSalesSummary();
		System.out.println("ViewSalesSummary : True");
	}
}

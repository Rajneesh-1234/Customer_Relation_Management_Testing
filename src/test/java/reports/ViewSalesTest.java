package reports;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import prodreports.ViewSales;
import utils.WaitUtils;

public class ViewSalesTest extends BaseTest{
	private ViewSales viewSales;
	@BeforeClass
	public void initPages() {
		viewSales= new ViewSales(DriverFactory.getDriver());
	}
	
	@Test(description = "view sales test here")
	public void testSale() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewSales.viewSales();
		System.out.println("ViewSales: True");
	}
}

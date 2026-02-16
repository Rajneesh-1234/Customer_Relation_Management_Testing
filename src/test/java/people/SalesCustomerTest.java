package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class SalesCustomerTest extends BaseTest{
	private SalesCustomer salesCustomer;
	@BeforeClass
	public void initPages() {
		salesCustomer = new SalesCustomer(DriverFactory.getDriver());
	}
	
	@Test(description = "sales customer test here")
	public void testSalesCustomer() {
		WaitUtils.getWait(DriverFactory.getDriver());
		salesCustomer.salesCustomer();
	}
}

package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class AddCustomerTest extends BaseTest{
	private AddCustomer addCustomer;
	@BeforeClass
	public void initPages() {
		addCustomer = new AddCustomer(DriverFactory.getDriver());
	}
	
	@Test(description = "add customer test here")
	public void testViewPos() {
		WaitUtils.getWait(DriverFactory.getDriver());
		addCustomer.createCustomerBtn();
	}
}

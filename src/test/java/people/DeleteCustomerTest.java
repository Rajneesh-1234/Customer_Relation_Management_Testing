package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class DeleteCustomerTest extends BaseTest{
	private DeleteCustomer deleteCustomer;
	@BeforeClass
	public void initPages() {
		deleteCustomer = new DeleteCustomer(DriverFactory.getDriver());
	}
	
	@Test(description = "delete customer test here")
	public void testDeleteCustomer() {
		WaitUtils.getWait(DriverFactory.getDriver());
		deleteCustomer.deleteCustomer();
	}
}

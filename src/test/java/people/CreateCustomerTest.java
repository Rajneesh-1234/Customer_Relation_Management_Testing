package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;
import utils.WaitUtils;

public class CreateCustomerTest extends BaseTest{
	private CreateCustomer createCustomer;
	@BeforeClass
	public void initPages() {
		createCustomer = new CreateCustomer(DriverFactory.getDriver());
	}
	
	@Test(description = "create customer test here")
	public void testCreateCustomer() {
		WaitUtils.getWait(DriverFactory.getDriver());
		String name=ConfigReader.get("name");
		String phone=ConfigReader.get("phone");
		String address=ConfigReader.get("address");
		createCustomer.createCustomer(name,phone,address);
	}
}

package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;
import utils.WaitUtils;

public class EditCustomerTest extends BaseTest{
	private EditCustomer editCustomer;
	@BeforeClass
	public void initPages() {
		editCustomer = new EditCustomer(DriverFactory.getDriver());
	}
	
	@Test(description = "edit customer test here")
	public void testEditCustomer() {
		WaitUtils.getWait(DriverFactory.getDriver());
		String name=ConfigReader.get("name");
		String phone=ConfigReader.get("phone");
		String address=ConfigReader.get("address");
		editCustomer.editCustomer(name,phone,address);
	}
}

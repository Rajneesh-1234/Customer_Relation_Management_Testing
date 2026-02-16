package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;
import utils.WaitUtils;

public class SearchCustomerTest extends BaseTest{
	private SearchCustomer searchCustomer;
	@BeforeClass
	public void initPages() {
		searchCustomer = new SearchCustomer(DriverFactory.getDriver());
	}
	
	@Test(description = "search customer test here")
	public void testViewCustomer() {
		WaitUtils.getWait(DriverFactory.getDriver());
		searchCustomer.searchCustomer(ConfigReader.get("name"));
	}

}

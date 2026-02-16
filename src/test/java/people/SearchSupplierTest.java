package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;
import utils.WaitUtils;

public class SearchSupplierTest extends BaseTest{
	private SearchSupplier searchSupplier;
	@BeforeClass
	public void initPages() {
		searchSupplier = new SearchSupplier(DriverFactory.getDriver());
	}
	
	@Test(description = "search customer test here")
	public void testViewSupplier() {
		WaitUtils.getWait(DriverFactory.getDriver());
		searchSupplier.searchSupplier(ConfigReader.get("name"));
	}

}

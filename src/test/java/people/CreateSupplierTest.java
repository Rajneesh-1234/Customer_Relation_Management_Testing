package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;
import utils.WaitUtils;

public class CreateSupplierTest extends BaseTest{
	private CreateSupplier createSupplier;
	@BeforeClass
	public void initPages() {
		createSupplier = new CreateSupplier(DriverFactory.getDriver());
	}
	
	@Test(description = "create supplier test here")
	public void testCreateSupplier() {
		WaitUtils.getWait(DriverFactory.getDriver());
		String name=ConfigReader.get("name");
		String phone=ConfigReader.get("phone");
		String address=ConfigReader.get("address");
		createSupplier.createSupplier(name,phone,address);
	}
}

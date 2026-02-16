package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;
import utils.WaitUtils;

public class EditSupplierTest extends BaseTest{
	private EditSupplier editSupplier;
	@BeforeClass
	public void initPages() {
		editSupplier = new EditSupplier(DriverFactory.getDriver());
	}
	
	@Test(description = "edit customer test here")
	public void testEditSupplier() {
		WaitUtils.getWait(DriverFactory.getDriver());
		String name=ConfigReader.get("name");
		String phone=ConfigReader.get("phone");
		String address=ConfigReader.get("address");
		editSupplier.editSupplier(name,phone,address);
	}
}

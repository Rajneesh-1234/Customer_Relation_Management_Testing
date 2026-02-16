package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class AddSupplierTest extends BaseTest{
	private AddSupplier addSupplier;
	@BeforeClass
	public void initPages() {
		addSupplier = new AddSupplier(DriverFactory.getDriver());
	}
	
	@Test(description = "add supplier test here")
	public void testAddSupplier() {
		WaitUtils.getWait(DriverFactory.getDriver());
		addSupplier.addSupplierBtn();
	}
}

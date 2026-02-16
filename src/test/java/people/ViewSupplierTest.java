package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewSupplierTest extends BaseTest{
	private ViewSupplier viewSupplier;
	@BeforeClass
	public void initPages() {
		viewSupplier = new ViewSupplier(DriverFactory.getDriver());
	}
	
	@Test(description = "view supplier test here")
	public void testViewSupplier() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewSupplier.viewSupplier();
	}
}

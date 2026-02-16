package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class DeleteSupplierTest extends BaseTest{
	private DeleteSupplier deleteSupplier;
	@BeforeClass
	public void initPages() {
		deleteSupplier = new DeleteSupplier(DriverFactory.getDriver());
	}
	
	@Test(description = "delete supplier test here")
	public void testDeleteSupplier() {
		WaitUtils.getWait(DriverFactory.getDriver());
		deleteSupplier.deleteSupplier();
	}
}

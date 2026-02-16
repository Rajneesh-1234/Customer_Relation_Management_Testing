package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewProductImportTest extends BaseTest{
	private ViewProductImport viewProductImport;
	@BeforeClass
	public void initPages() {
		viewProductImport = new ViewProductImport(DriverFactory.getDriver());
	}
	
	@Test(description = "view product import test here")
	public void testProductImport() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewProductImport.viewProductImport();
		System.out.println("ViewProductImport: True");
	}

}

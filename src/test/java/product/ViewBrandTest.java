package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewBrandTest extends BaseTest{
	private ViewBrand viewBrand;
	@BeforeClass
	public void initPages() {
		viewBrand= new ViewBrand(DriverFactory.getDriver());
	}
	
	@Test(description = "view brand test here")
	public void testBrand() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewBrand.viewBrand();
		System.out.println("ViewBrand: True");
	}
}

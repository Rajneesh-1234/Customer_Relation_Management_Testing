package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewUnitTest extends BaseTest{
	private ViewUnit viewUnit;
	@BeforeClass
	public void initPages() {
		viewUnit = new ViewUnit(DriverFactory.getDriver());
	}
	
	@Test(description = "view unit test here")
	public void testUnit() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewUnit.viewUnit();
		System.out.println("ViewUnit: True");
	}
}

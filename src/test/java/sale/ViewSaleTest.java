package sale;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewSaleTest extends BaseTest{
	private ViewSale viewSale;
	@BeforeClass
	public void initPages() {
		viewSale= new ViewSale(DriverFactory.getDriver());
	}
	
	@Test(description = "view sale test here")
	public void testSale() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewSale.viewSale();
		System.out.println("ViewSale: True");
	}
}

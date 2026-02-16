package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewCustomerTest extends BaseTest{
	private ViewCustomer viewCustomer;
	@BeforeClass
	public void initPages() {
		viewCustomer = new ViewCustomer(DriverFactory.getDriver());
	}
	
	@Test(description = "view people test here")
	public void testViewCustomer() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewCustomer.viewCustomer();
		if(viewCustomer.isViewCustomer()) {
			System.out.println("View Customer: True");
		}else {
			System.out.println("View Customer: False");
		}
	}
}

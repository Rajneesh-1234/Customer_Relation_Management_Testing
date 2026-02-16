package role;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import sale.ViewSale;
import utils.WaitUtils;

public class ViewUserManagementTest extends BaseTest{
	private ViewUserManagement viewUserManagement;
	@BeforeClass
	public void initPages() {
		viewUserManagement= new ViewUserManagement(DriverFactory.getDriver());
	}
	
	@Test(description = "view user management test here")
	public void testSale() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewUserManagement.viewUserManagement();
		System.out.println("ViewUserManagement : True");
	}
}

package role;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import sale.ViewSale;
import utils.WaitUtils;

public class ViewRolePermissionTest extends BaseTest{
	private ViewRolePermission viewRolePermission;
	@BeforeClass
	public void initPages() {
		viewRolePermission= new ViewRolePermission(DriverFactory.getDriver());
	}
	
	@Test(description = "view role permission test here")
	public void testRolePermission() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewRolePermission.viewRolePermission();
		System.out.println("ViewRolePermission : True");
	}
}

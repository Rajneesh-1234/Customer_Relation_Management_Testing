package role;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import sale.ViewSale;
import utils.WaitUtils;

public class ViewPermissionTest extends BaseTest{
	private ViewPermission viewPermission;
	@BeforeClass
	public void initPages() {
		viewPermission= new ViewPermission(DriverFactory.getDriver());
	}
	
	@Test(description = "view permission test here")
	public void testPermission() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewPermission.viewPermission();
		System.out.println("ViewPermission : True");
	}
}

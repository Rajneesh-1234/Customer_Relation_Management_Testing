package role;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewRolesTest extends BaseTest{
	private ViewRoles viewRoles;
	@BeforeClass
	public void initPages() {
		viewRoles= new ViewRoles(DriverFactory.getDriver());
	}
	
	@Test(description = "view roles test here")
	public void testRoles() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewRoles.viewRoles();
		System.out.println("ViewRoles : True");
	}
}

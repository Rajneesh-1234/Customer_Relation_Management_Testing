package logout;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import role.ViewRolePermission;
import utils.WaitUtils;

public class LoginTest extends BaseTest{
	private Logout logout;
	@BeforeClass
	public void initPages() {
		logout= new Logout(DriverFactory.getDriver());
	}
	
	@Test(description = "view logout test here")
	public void testLogout() {
		WaitUtils.getWait(DriverFactory.getDriver());
		logout.logout();
		System.out.println("Logout : True");
	}
}

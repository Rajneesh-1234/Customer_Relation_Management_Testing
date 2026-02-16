package profile;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class ViewProfileTest extends BaseTest{
	private ViewProfile viewProfile;
	@BeforeClass
	public void initPages() {
		viewProfile = new ViewProfile(DriverFactory.getDriver());
	}

	@Test(description = "view profile test")
	public void testViewProfile() {
		viewProfile.viewProfile();;
	}
}

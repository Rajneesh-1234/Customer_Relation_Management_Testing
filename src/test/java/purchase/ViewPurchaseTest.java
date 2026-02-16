package purchase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewPurchaseTest extends BaseTest{
	private ViewPurchase viewPurchase;
	@BeforeClass
	public void initPages() {
		viewPurchase= new ViewPurchase(DriverFactory.getDriver());
	}
	
	@Test(description = "view purchase test here")
	public void testPurchase() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewPurchase.viewPurchase();
		System.out.println("ViewPurchase: True");
	}
}

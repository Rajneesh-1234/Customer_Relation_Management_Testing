package purchase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import sale.ViewSale;
import utils.WaitUtils;

public class ViewPurchaseCreateTest extends BaseTest{
	private ViewPurchaseCreate viewPurchaseCreate;
	@BeforeClass
	public void initPages() {
		viewPurchaseCreate= new ViewPurchaseCreate(DriverFactory.getDriver());
	}
	
	@Test(description = "view purchase create test here")
	public void testPurchaseCreate() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewPurchaseCreate.viewPurchaseCreate();
		System.out.println("ViewPurchaseCreate: True");
	}
}

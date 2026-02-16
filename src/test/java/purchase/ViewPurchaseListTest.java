package purchase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import sale.ViewSale;
import utils.WaitUtils;

public class ViewPurchaseListTest extends BaseTest{
	private ViewPurchaseList viewPurchaseList;
	@BeforeClass
	public void initPages() {
		viewPurchaseList= new ViewPurchaseList(DriverFactory.getDriver());
	}
	
	@Test(description = "view purchase list test here")
	public void testPurchaseList() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewPurchaseList.viewPurchaseList();
		System.out.println("ViewPurchaseList: True");
	}
}

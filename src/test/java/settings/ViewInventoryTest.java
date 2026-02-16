package settings;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import prodreports.ViewInventory;
import sale.ViewSaleList;
import utils.WaitUtils;

public class ViewInventoryTest extends BaseTest{
	private ViewInventory viewInventory;
	@BeforeClass
	public void initPages() {
		viewInventory= new ViewInventory(DriverFactory.getDriver());
	}
	
	@Test(description = "view inventory test here")
	public void testInventory() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewInventory.viewInventory();
		System.out.println("ViewInventory : True");
	}
}

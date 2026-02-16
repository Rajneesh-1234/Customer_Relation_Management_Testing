package sale;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewSaleListTest extends BaseTest{
	private ViewSaleList viewSaleList;
	@BeforeClass
	public void initPages() {
		viewSaleList= new ViewSaleList(DriverFactory.getDriver());
	}
	
	@Test(description = "view sale list test here")
	public void testSaleList() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewSaleList.viewSaleList();
		System.out.println("ViewSaleList: True");
	}
}

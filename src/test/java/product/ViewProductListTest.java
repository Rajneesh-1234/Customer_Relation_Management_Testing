package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewProductListTest extends BaseTest{
	private ViewProductList viewProductList;
	@BeforeClass
	public void initPages() {
		viewProductList = new ViewProductList(DriverFactory.getDriver());
	}
	
	@Test(description = "view people test here")
	public void testViewProductList() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewProductList.viewProductList();
		System.out.println("ViewProductList : True");
	}
}

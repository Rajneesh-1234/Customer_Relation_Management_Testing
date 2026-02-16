package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewCategoryTest extends BaseTest{
	private ViewCategory viewCategory;
	@BeforeClass
	public void initPages() {
		viewCategory= new ViewCategory(DriverFactory.getDriver());
	}
	
	@Test(description = "view category test here")
	public void testCategory() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewCategory.viewCategory();
		System.out.println("ViewCategory: True");
	}
}

package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewProductTest extends BaseTest{
	private ViewProduct viewProduct;
	@BeforeClass
	public void initPages() {
		viewProduct = new ViewProduct(DriverFactory.getDriver());
	}
	
	@Test(description = "view people test here")
	public void testProduct() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewProduct.viewProduct();
		System.out.println("ViewProduct: True");
	}
}

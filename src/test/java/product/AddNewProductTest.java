package product;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class AddNewProductTest extends BaseTest{
	private AddNewProductBtn addNewProductBtn;
	@BeforeClass
	public void initPages() {
		addNewProductBtn = new AddNewProductBtn(DriverFactory.getDriver());
	}
	
	@Test(description = "view people test here")
	public void testAddNewProductBtn() {
		WaitUtils.getWait(DriverFactory.getDriver());
		addNewProductBtn.addNewButton();
		System.out.println("AddNewProduct : True");
	}
}

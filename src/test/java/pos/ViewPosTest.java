package pos;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;

public class ViewPosTest extends BaseTest{
	private ViewPos viewPos;
	@BeforeClass
	public void initPages() {
		viewPos = new ViewPos(DriverFactory.getDriver());
	}
	
	@Test(description = "view pos test here")
	public void testViewPos() {
		viewPos.viewPos();
		if(viewPos.isOpenViewPos()) {
			System.out.println("cart page open successful!");
		}else {
			System.out.println("cart page open unsuccessful!");
		}
	}
	
}

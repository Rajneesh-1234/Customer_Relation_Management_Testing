package people;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewPeopleTest extends BaseTest{
	private ViewPeople viewPeople;
	@BeforeClass
	public void initPages() {
		viewPeople = new ViewPeople(DriverFactory.getDriver());
	}
	
	@Test(description = "view people test here")
	public void testPeople() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewPeople.viewPeople();
		System.out.println("People : True");
	}
}

package pos;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import config.ConfigReader;

public class SearchItemTest extends BaseTest{
	private SearchItem searchItem;
	@BeforeClass
	public void initPages() {
		searchItem = new SearchItem(DriverFactory.getDriver());
	}
	
	@Test(description = "view pos test here")
	public void testViewPos() {
		searchItem.searchItem(ConfigReader.get("item-name1"));
	}

}

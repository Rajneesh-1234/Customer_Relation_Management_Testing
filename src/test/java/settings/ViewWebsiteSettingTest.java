package settings;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import sale.ViewSaleList;
import utils.WaitUtils;

public class ViewWebsiteSettingTest extends BaseTest{
	private ViewWebsiteSettings viewWebsiteSettings;
	@BeforeClass
	public void initPages() {
		viewWebsiteSettings= new ViewWebsiteSettings(DriverFactory.getDriver());
	}
	
	@Test(description = "view website settings test here")
	public void testWebsiteSettings() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewWebsiteSettings.viewWebsiteSettings();
		System.out.println("ViewWebsiteSettings : True");
	}
}

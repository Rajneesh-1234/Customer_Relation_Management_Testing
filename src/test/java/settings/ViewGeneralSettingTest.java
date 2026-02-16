package settings;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverFactory;
import sale.ViewSaleList;
import utils.WaitUtils;

public class ViewGeneralSettingTest extends BaseTest{
	private ViewGeneralSetting viewGeneralSetting;
	@BeforeClass
	public void initPages() {
		viewGeneralSetting= new ViewGeneralSetting(DriverFactory.getDriver());
	}
	
	@Test(description = "view general settings test here")
	public void testGeneralSetting() {
		WaitUtils.getWait(DriverFactory.getDriver());
		viewGeneralSetting.viewGeneralSettings();
		System.out.println("ViewGeneralSetting : True");
	}
}

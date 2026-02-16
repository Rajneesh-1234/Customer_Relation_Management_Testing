package base;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

import config.ConfigReader;

@Listeners(listeners.TestListener.class)
public class BaseTest {
	@BeforeSuite
	public void setup() {
		DriverFactory.initDriver();
		DriverFactory.getDriver().get(ConfigReader.get("url"));
	}

	@AfterSuite
	public void tearDown() throws InterruptedException {
		DriverFactory.quitDriver();
	}
}

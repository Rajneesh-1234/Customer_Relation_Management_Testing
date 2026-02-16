package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

	private static Properties prop = new Properties();

	static {
		try {
			InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream("config/dev.properties");
			prop.load(is);
		} catch (Exception e) {
			throw new RuntimeException("Config file not found");
		}
	}

	public static String get(String key) {
		return prop.getProperty(key);
	}
}

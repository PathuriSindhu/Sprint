package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {

	public String Toreaddata(String key) throws IOException {
		FileInputStream fis= new FileInputStream("./src/test/resources/ConfigurationData/practo.properties");
		Properties prop =new Properties();
		prop.load(fis);
		String data=prop.getProperty(key);
		return data;
	}
}

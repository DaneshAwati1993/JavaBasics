package Day_41;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {

		//Location of Properties file
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\Config.Properties");
		
		//loading properties file : 
		Properties propertiesobj = new Properties();
		propertiesobj.load(file);

		//Reading properties file : 
		String url = propertiesobj.getProperty("appurl");
		String email = propertiesobj.getProperty("email");
		String pwd = propertiesobj.getProperty("password");
		String ordid = propertiesobj.getProperty("orderid");
		String custid = propertiesobj.getProperty("customerid");
		
		System.out.println(url+" "+email+" "+pwd+" "+ordid+" "+custid);


		//Reading all the keys from properties file
		
		Set<String> Keys = propertiesobj.stringPropertyNames();
		System.out.println(Keys);
		
		Set<Object> keyset= propertiesobj.keySet();
		System.out.println(keyset);
		
		//Reading all the values from properties file
		Collection<Object> Values = propertiesobj.values();
		System.out.println(Values);


	}

}

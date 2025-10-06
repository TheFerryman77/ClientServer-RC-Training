package server.config;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class FileProperties {
	
	// ==========================================================================================

	private Properties configProperties = new Properties();
	private static FileProperties instance = new FileProperties();
	
	// ==========================================================================================

	private FileProperties() {
		super();
		
		File f = new File(System.getProperty("app.property.file"));
		
		try {
			this.configProperties.load(new FileInputStream(f));
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("No configuration available!");
		}
	
	}

	// ==========================================================================================

	public static FileProperties getInctance() {
		return instance; 
	} 
	
	
	// ==========================================================================================
	
	public String getProperty(String propertyName) {
		return this.configProperties.getProperty(propertyName);
	}


	// ------------------------------------------------------------------------------------------

	public int getPropertyAsInt(String propertyName) {
		return Integer.parseInt(this.configProperties.getProperty(propertyName));
	}


	// ------------------------------------------------------------------------------------------

	/**
	 * The function iterates over a property with name and incrementing index until no further element is found
	 * 
	 * @param propertyName
	 * @return array: propertyName[0] ... propertyName[n]
	 */
	public String[] getPropertyIndexedArray(String propertyName) {
		
		List<String> propertyElementList = new ArrayList<String>();
		int index = 0;
	
		String property = propertyName +"["+ index +"]";
		
		while(this.configProperties.containsKey(property)) {
			propertyElementList.add(property);
			index++;
			property = propertyName +"["+ index +"]";
		} 
	
		String ret[] = new String[propertyElementList.size()];  
		propertyElementList.toArray(ret);
		
		return ret;
		
	}


	// ==========================================================================================

}

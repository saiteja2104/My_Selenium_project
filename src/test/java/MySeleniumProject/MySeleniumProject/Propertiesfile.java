package MySeleniumProject.MySeleniumProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Properties;
import java.util.Set;

public class Propertiesfile {
	public static void main(String[] args) throws IOException {
		File file=new File("directory.properties");
		
		
		file.createNewFile();
		file.exists();
		
		 Properties prop=new Properties(); 
		 FileOutputStream fos=new FileOutputStream(file); 
		 prop.setProperty("name","Saiteja");
		 prop.setProperty("Clg", "VGNT");
		 prop.setProperty("Branch", "EIE");
		 prop.store(fos, "DATA");
		 FileInputStream fis=new FileInputStream(file);
		 prop.load(fis);
		 Set<Object> keys=prop.keySet();
		 Collection<Object> values=prop.values();
		 System.out.println(prop.getProperty("name"));
		// System.out.println(keys);
		 
		
		/*
		 * FileInputStream fis=new FileInputStream(file); prop.load(fis);
		 */
		
	}	

}

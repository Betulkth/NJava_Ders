package com.neotech.lesson32_FileReadandWrite;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class PropertiesFileReading {

	public static void main(String[] args) throws IOException {
		
		// project -> new -> folder
		// project -> new -> file
		// input(get-read) stream, output(write) stream
		
		// properties is an object is extends a map-hashtable(K, V)
		
		
		// locating the file
		
		//1. Location ==  this is where the file is located
		String filePath = "C:/Users/betul/eclipse-workspace_b3/JavaDersler/configs/example.properties";
		
		//2. Am I reading or writing == FileInputStream
		
		FileInputStream fis = new FileInputStream(filePath);
		
		
		// these next steps are specific to .properties file type
		
		//3. create a properties object 
		
		Properties prop = new Properties();
		
		//4. Load the data in the properties object
		
		prop.load(fis);
		
		
		// lets read the data
		
		String name = prop.getProperty("name");
		System.out.println("name -> " + name );
		
		// it will not give the value, keys are case sensitive
		String lastName = prop.getProperty("lastname");
		System.out.println("lastName -> " + lastName);
		
		System.out.println("-----------------------------------");
		
		
		Set<Object> keys = prop.keySet();
		
		Collection<Object> values = prop.values();
		
		System.out.println(keys);
		
		System.out.println(values);
		
		for(Object key : keys) {
			System.out.println(key);
		}
		System.out.println();
		
		
		
		for(Object val : values) {
			System.out.println(val);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}

package com.neotech.lesson25_AbstractandInterface;

public class FileTest {

	public static void main(String[] args) {
		
		
		File f1 = new JavaFile();
		File f2 = new WordFile();
		File f3 = new PdfFile();
		
		File[] files = {f1, f2, f3};
		
		for(File el : files) {
			el.edit();
			el.close();
			el.open();
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

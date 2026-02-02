package com.neotech.lesson25_AbstractandInterface;

public abstract class Phone {
	
	public void call() {
		System.out.println("Phone make calls!");
	}
	
	public void text() {
		System.out.println("Phones send text messages!");
	}
	
	
	// abstract method has no body
	// functionalty, inside of the method: we dont know --> abstract
	// sinif ismi ve method ismi abstract olmali
	// yazdigimiz methodunun ne yaptigini biliyor ve cagiriyoruz ancak 
	//body- functionalty kismini methodun gorevini nasil yaptigini bilmiyoruz
	// bu yuzden body yok
	
	// unimplemented method -> abstract method 
	public abstract void takePicture();
	
	public abstract void playMusic();
	
	

}

class Iphone extends Phone{
	
	@Override
	public void call() {
		System.out.println("IPhones can also do Facetime calls!");
	}
	
	@Override // Abstract method
	public void takePicture() {
		System.out.println("Iphones take the best picture");
		
	}
	
	@Override // abstract method
	public void playMusic() {
		System.out.println("Iphones play music");
		
	}
	
	
	
	
	
	
}

class Samsung extends Phone{

	@Override
	public void takePicture() {
		System.out.println("Samsung takes better picture");
		
	}

	@Override
	public void playMusic() {
		System.out.println("Samsung play music");
		
	}
	
	public void googlePlay() {
		System.out.println("Samsung has google play");
		
	}
	
	// ayni zamanda baska bir sub classi abstract olarak tanimlayabilir ancak
	// ana siniftaki tum abstract methodlari tekrar yazmak zorunda degiliz
	
	
	
	
	
}

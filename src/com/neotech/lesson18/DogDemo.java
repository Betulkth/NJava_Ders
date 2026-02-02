package com.neotech.lesson18;

public class DogDemo {

	public static void main(String[] args) {
		
		
		Dog dog1 = new Dog();
		
		
		dog1.name = "Mars";
		dog1.age = 1;
//		dog1.breed = "Golden";
		dog1.displayDogInfo();
		
		
		
		Dog dog2 = new Dog();
		dog2.name = "Kofte";
		dog2.age = 2;
		dog2.displayDogInfo();
		dog2.breed = "Golden"; // bundan sonraki butun cinsleri golden olarak devam edicek
		                       // statid methodu bunu sagliyor. it is not instant anymore
		dog1.displayDogInfo();
		dog2.displayDogInfo();
		
		Dog dog3 = new Dog();
		dog3.name = "Cookie";
		dog3.age = 3;
		dog3.displayDogInfo();
		
		dog1.displayDogInfo();
		
		Dog.breed = "Shepperd";
		dog1.displayDogInfo();
		
		
		
		
		
		

	}

}

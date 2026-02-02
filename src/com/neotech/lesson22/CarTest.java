package com.neotech.lesson22;

public class CarTest {

	public static void main(String[] args) {
		
		Car car = new Car();
		Car car2 = new Car("Toyota", "Cambry", 2020);
		
		SportsCar sp = new SportsCar();
		SportsCar sp2 = new SportsCar("Honda", "Model", 2022, "Automatic", 200);
		
		FamilyCar fm = new FamilyCar();
		FamilyCar fm2 = new FamilyCar("Toyota", "4Runner", 2024, true, 5 );
		
		LuxurySportsCar fancycar = new LuxurySportsCar ();
		LuxurySportsCar fancycar2 = new LuxurySportsCar ("Honda", "Model", 2022, "Automatic", 200, true);

	}

}

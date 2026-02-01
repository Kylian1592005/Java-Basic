class Car {
	String make;
	String color;
	int year;
	static int count;

	public Car(String make, String color, int year) {
		// this.make refers to a instance variable
		// make refers to a local variable
		this.make = make;
		this.color = color;
		this.year = year;

		count++;
		System.out.println("car object: " + count);
	}

	public void carInfo() {
		System.out.println("\tMake: " + make);
		System.out.println("\tColor: " + color);
		System.out.println("\tModel year: " + year);
	}

	public static void main(String[] args) {
		Car car1 = new Car("BMW", "Pink", 2040);
		Car car2 = new Car("Mercedes", "White", 2020);
		Car car3 = new Car("Tesla", "Red", 2018);

		Car [] cars = {car1,car2,car3};

		for(int i=0; i < cars.length; i++) {
			System.out.println("CAR-" + (i+1));
			cars[i].carInfo();
		}

		System.out.print("\n");

		System.out.println("MAKE");
		for(int i=0; i<cars.length; i++) {
			System.out.println("\t" + cars[i].make);
		}
	}
} 
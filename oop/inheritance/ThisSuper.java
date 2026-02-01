class Animal {
	String name;

	public Animal(String name) {
		this.name = name;
	}
}

class Dog extends Animal {
	String breed;

	public Dog(String name, String breed) {
		// call to a parent's constructor(Animal)
		// super constructor --> first statement
		super(name);
		this.breed = breed;
	}
}

class ThisSuper {
	public static void main(String[] args) {
		Dog dog = new Dog("Bobby", "Giant Alasaka");

		System.out.println("name: " + dog.name);
		System.out.println("breed: " + dog.breed);
	}
}
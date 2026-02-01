import java.util.Scanner;

class Dog {
	String breed;
	String name;

	public Dog(String breed, String name) {
		this.breed = breed;
		this.name = name;
	}

	public void display() {
		System.out.println("\tBreed: " + breed);
		System.out.println("\tName: " + name);
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter total dogs: ");
		int total = scanner.nextInt();
		scanner.nextLine();

		Dog[] dogs = new Dog[total];

		for(int i=0; i<dogs.length; i++) {
			System.out.println("DOG-" + (i+1));

			System.out.print("\tBreed: ");
			String breed = scanner.nextLine();

			System.out.print("\tName: ");
			String name = scanner.nextLine();

			Dog dog = new Dog(breed, name);

			dogs[i] = dog;
		}

		for(int i=0; i<dogs.length; i++) {
			System.out.println("DOGS[" + i + "]");
			dogs[i].display();
		}

	}
}
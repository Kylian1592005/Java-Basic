import java.util.Scanner;

class CheckAge {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print ("Enter your age: ");
		int age = scanner.nextInt();

		if (age >= 18 && age <= 60) {
			System.out.println("Access granted");
		}
		else {
			System.out.println("Access denied!");
		}
	}
}
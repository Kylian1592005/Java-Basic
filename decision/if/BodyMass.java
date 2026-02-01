import java.util.Scanner;

class BodyMass {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter your weight: ");
		Double inputUserWeight = scanner.nextDouble();

		if (inputUserWeight < 18.5) {
			System.out.println("Underweight");
		}
		else if (inputUserWeight >= 18.5 && inputUserWeight <= 24.9) {
			System.out.println("Normal weight");
		}
		else if (inputUserWeight >= 25.0 && inputUserWeight <= 29.9) {
			System.out.println("Overweight");
		}
		else if (inputUserWeight >= 30.0 && inputUserWeight <= 34.9) {
			System.out.println("Obesity class I");
		}
		else if (inputUserWeight >= 35.0 && inputUserWeight <= 39.9) {
			System.out.println("Obesity class II");
		}
		else if (inputUserWeight >= 40) {
			System.out.println("Obesity class III");
		}

	}
}
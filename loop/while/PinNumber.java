import java.util.Scanner;

class PinNumber {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int dbPin = 7012;
		boolean exit = true;

		while(exit) {
			System.out.print("Enter your PIN: ");
			int inputPin = scanner.nextInt();

			if (inputPin == dbPin) {
				System.out.println("Login successfully.");
				exit = false;
			}
			else {
				System.out.println("Incorrect your PIN. Please try again!");
			}
		}

	}
}
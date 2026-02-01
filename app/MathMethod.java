import java.util.Scanner;

class MathMethod {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		boolean exit = true;
		int result = 0;

		do {
			System.out.print("enter first number: ");
			int num1 = scanner.nextInt();

			System.out.print("enter second number: ");
			int num2 = scanner.nextInt();

			System.out.println("1- MAX");
			System.out.println("2- MIN");
			System.out.println("0- Exit");
			System.out.print("Choose an option: ");
			int action = scanner.nextInt();

			switch(action) {
				case 1:
					result = max(num1, num2);
					break;

				case 2:
					result = min(num1, num2);
					break;

				case 0:
					System.out.println("Exiting system.");
					exit = false;
					break;

				default:
				System.out.println("Invalid option!");			
			}

			System.out.println("Result: " + result);
		} while(exit);

		scanner.close();
	}

	public static int max(int a, int b) {
		return (a > b) ? a : b;
	}

	public static int min(int a, int b) {
		return (a < b) ? a : b;
	}
}
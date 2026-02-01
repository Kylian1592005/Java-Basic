import java.util.Scanner;

class Calculator {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		boolean isExit = true;

		do {
			System.out.print("enter first number: ");
			int num1 = scanner.nextInt();

			System.out.print("enter second number: ");
			int num2 = scanner.nextInt();

			System.out.print("choose option[+,-,*,/]: ");
			int operator = scanner.nextInt();

			switch(operator) {
				case 1:
					System.out.println("Sum["+ num1 + "+" + num2 + "]: " +(num1 + num2));
					break;

				case 2:
					System.out.println("Sub["+ num1 + "-" + num2 + "]: " +(num1 - num2));
					break;

				case 3:
					System.out.println("Mul["+ num1 + "*" + num2 + "]: " +(num1 * num2));
					break;

				case 4:
					System.out.println("Div["+ num1 + "/" + num2 + "]: " +(num1 / num2));
					break;		

				default:
					System.out.println("Invalid operator");
			}

			System.out.print("Calculate again[y/n]?");
			int again = scanner.nextInt();

			if(again == 0) {
				isExit = false;
				System.out.println("Exit app");
			}

		} while(isExit);
	}
}
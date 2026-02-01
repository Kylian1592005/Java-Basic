import java.util.Scanner;

class WhileScanner {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("enter a number: ");
		int num = scanner.nextInt();

		int i = 1;
		while(i <= 12) {
			System.out.println(num + " * " + i + " = " + (num * i));
			i++;

		}

	}
}
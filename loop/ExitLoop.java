import java.util.Scanner;

class ExitLoop {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int exit;
		do {
			System.out.print("0 to exit: ");
			exit = scanner.nextInt();
		} while (exit != 0);
	}
}
import java.util.Scanner;

class WhileLoopScanner {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("enter start number: ");
		int start = scanner.nextInt();

		System.out.print("enter end number: ");
		int end = scanner.nextInt();

		int i = start;

		while(i <= end) {
			System.out.println("i: " + i);
			i++;
		}
	}
}
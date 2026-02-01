import java.util.Scanner;

class MyScanner {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);

		System.out.print("enter first number: ");
		int a = scanner.nextInt();

		System.out.print("enter second number: ");
		int b = scanner.nextInt();

		System.out.println("add[" + a + "+" + b + "]: " + (a+b));
		System.out.println("sub[" + a + "-" + b + "]: " + (a-b));
		System.out.println("mul[" + a + "*" + b + "]: " + (a*b));
		System.out.println("div[" + a + "/" + b + "]: " + (a/b));
		System.out.println("mod[" + a + "%" + b + "]: " + (a%b));

	}
} 
import java.util.Scanner;

class LoginProcess {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);

		String dbUserName = "Runningman";
		int dbPassword = 7012;

		System.out.print("Enter your name: ");
		String inputUserName = scanner.nextLine();

		System.out.print("Enter your password: ");
		int inputPassword = scanner.nextInt();

		// (String = String)
		if (inputUserName.equals(dbUserName) && inputPassword == dbPassword) {
			System.out.println("Login successful. Welcome " + inputUserName);
		}
		else {
			System.out.println("Incorrect your name or password!");
		}

	}
}
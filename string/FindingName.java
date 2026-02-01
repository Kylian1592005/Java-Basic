import java.util.Scanner;

class FindingName {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		String[] users = {"Alice", "Bob", "Charlie"};
		boolean isFound = false;

		System.out.print("Enter user name for the search: ");
		String inputName = scanner.nextLine();

		for(int i=0; i < users.length; i++) {
			if(users[i].equalsIgnoreCase(inputName)) {
				isFound = true;
				break;
			}
		}

		if(isFound) {
			System.out.println(inputName + " is found.");
		} else {
			System.out.println(inputName + " is not found.");
		}

	}
}
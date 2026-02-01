import java.util.Scanner;

class SearchBeginningCharacter {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		String[] users = {"Alice", "Altoln John", "Bob", "Bobby Soxer", "John"};
		int total = 0;
		int other = 0;

		System.out.println("USERS");
		for(int i=0; i<users.length; i++) {
			System.out.println("\t" + users[i]);
		}

		System.out.print("Enter the beginning of the letter you want to find: ");
		String name = scanner.next();

		for(int i=0; i<users.length; i++) {
			if(users[i].toLowerCase().startsWith(name)) {
				users[i] = users[i] + " (*)";
				total++;
			}
			else 
				other++;
		}

		System.out.println("USERS");
		for(int i=0; i<users.length; i++) {
			System.out.println("\t" + users[i]);
		}

		System.out.println("TOTAL: " + total);
		System.out.println("OTHER: " + other);
	}
}
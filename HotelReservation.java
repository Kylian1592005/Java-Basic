import java.util.Scanner;

class HotelReservation {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter customer name: ");
		String name = scanner.nextLine();
		System.out.println();

		System.out.println("Hello, " + name + "!");

		System.out.println("Choose room type (1,2,3): ");
		System.out.println("1 : Sea View - $120");
		System.out.println("2 : Second Sea View - $80");
		System.out.println("3 : Garden View - $40");
		int type;
		do {
			System.out.print("Enter room type (1, 2, or 3): ");
			type = scanner.nextInt();

			if (type < 1 || type > 3) {
				System.out.println("Wrong, please choose again.");
			}
		} while (type < 1 || type > 3);
		System.out.println();

		System.out.println("Enter total room (1,2,3,4,etc...): ");
		int total = scanner.nextInt();
		System.out.println();

		System.out.println("Welcome to Ngapali Hotel");

		if (type == 1) {
			System.out.println("Total Price: $ " + (120 * total));
		} else if (type == 2) {
			System.out.println("Total Price: $ " + (80 * total));
		} else if (type == 3) {
			System.out.println("Total Price: $ " + (40 * total));
		} else {
			System.out.println("Something wrong. Please check again");
		}

		System.out.println();
		System.out.print("Do you want to continue the order (Y/N)? ");
		char continueOrder = scanner.next().charAt(0);

		if (continueOrder == 'Y' || continueOrder == 'y') {
			System.out.println("Order confirmed!");
		} else {
			System.out.println("Order canceled.");
		}
	}

}
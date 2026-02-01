import java.util.Scanner;

class Subject {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Web development subjects");
		System.out.println("1. HTML");
		System.out.println("2. CSS");
		System.out.println("3. JS");

		System.out.print("Choose an option [1,2,3]: ");
		int option = scanner.nextInt();

		switch(option) {
			case 1:
				System.out.println("You selected: HTMl");
				System.out.println("Hypertext Markup Language");
				break;

			case 2:
				System.out.println("You selected: CSS");
				System.out.println("Cascading Style Sheet");
				break;
				
			case 3:
				System.out.println("You selected: JavaScript");
				System.out.println("Programming Language");
				break;	

			default:
				System.out.println("Invalid option!");		
		}
		
	}
}
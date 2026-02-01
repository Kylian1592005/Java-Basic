import java.util.Scanner;

class ExitBreak {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		boolean isExit = true;

		do {
			System.out.println("Language");
			System.out.println("1- HTML");
			System.out.println("2- CSS");
			System.out.println("3- JavaScript");
			System.out.println("4- Exit");

			System.out.print("choose an option: ");
			int action = scanner.nextInt();

			switch(action) {
				case 1:
					System.out.println("Hypertext Markup Language");
					break;

				case 2:
					System.out.println("Cascading Stylesheet");
					break;
					
				case 3:
					System.out.println("JavaScript - Programming Language");
					break;		

				case 4:
					System.out.println("Exit");	
					isExit = false;
					break;

				default:
					System.out.println("Invalid option!");	
			}

		} while(isExit);
	}
}
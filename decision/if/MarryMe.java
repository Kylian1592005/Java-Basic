import java.util.Scanner;

class MarryMe {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Do you love me[yes/no]: ");
		String love = scanner.next().toLowerCase();

		if(love.equals("yes")) {
			System.out.println("I'm so happy.");

			// nested-if
			System.out.print("Will you marry me [yes/no]: ");
			String marry = scanner.next().toLowerCase();

			if(marry.equals("yes")) {
				System.out.println("Let's get married.");
			}
			else if(marry.equals("no")) {
				System.out.println("Oh......why not.");
			}
			else {
				System.out.println("Please answer with yes or no");
			}

		}
		else if(love.equals("no")) {
			System.out.println("Just be friend.");
		}
		else {
			System.out.println("Please answer with yes or no.");
		}
		
	}
}
import java.util.Scanner;

class Booking {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// boolean[] seats = new boolean[5];
		boolean[] seats = {false,true,false,false,false};

		System.out.println("A: Avaiable");
		System.out.println("-: Booked");

		do {
			for(int i=0; i<seats.length; i++) {
				if(seats[i] == false)
				System.out.print("A-" + (i+1) +"\t");
				else
					System.out.print("-\t");
			}
			System.out.print("\n");

			System.out.print("Enter seat number [1 to 5] or 0 to exit: ");
			int seatNumber = scanner.nextInt();

			if(seatNumber == 0) {
				System.out.println("Exiting the booking system.");
				break;
			} else if(seatNumber < 1 || seatNumber >seats.length ) {
				System.out.println("Invalid seat Number!");
			} else if(seats[seatNumber-1]) {
				System.out.println("Sorry, A-" + seatNumber + " is already taken");
			} else {
				System.out.println("Successfully");
				seats[seatNumber-1]= true;
			}

		} while(true);

	}
}
import java.util.Scanner;

class SeatBooking {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		boolean[] seats = {true, false, false, true};

		for(int i=0; i<seats.length; i++) {
			System.out.print(seats[i] + "\t");
		}

		System.out.print("\n");

		System.out.print("Enter seat number: ");
		int seatNumber = scanner.nextInt();

		if(seatNumber > 0 && seatNumber <= seats.length) {
			if(seats[seatNumber-1] == true) {
				System.out.println("Success");
				seats[seatNumber-1] = false;
			}
			else {
				System.out.println("Already taken.");
			}
		}
		else {
			System.out.println("Invalid seat selection!");
		}
		
		for(int i=0; i<seats.length; i++) {
			System.out.print(seats[i] + "\t");
		}
	}
}
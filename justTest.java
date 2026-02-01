import java.util.Scanner;

public class justTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Room types and their prices
        String[] roomTypes = {"Sea View", "Second Sea View", "Garden View"};
        int[] roomPrices = {120, 80, 40};

        // Enter customer name
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        // Display room options
        System.out.println("Choose room type (1,2,3):");
        System.out.println("1 : Sea View - $120");
        System.out.println("2 : Second Sea View - $80");
        System.out.println("3 : Garden View - $40");
        System.out.print("Enter room type (1, 2, or 3): ");
        int roomChoice = scanner.nextInt();

        // Validate room choice
        if (roomChoice < 1 || roomChoice > 3) {
            System.out.println("Invalid room type selected.");
            return;
        }

        // Enter total rooms
        System.out.print("Enter total room (1,2,3, etc.): ");
        int totalRooms = scanner.nextInt();

        // Calculate total price
        int pricePerRoom = roomPrices[roomChoice - 1];
        int totalPrice = pricePerRoom * totalRooms;

        // Display reservation summary
        System.out.println("\nWelcome to Ngapali Hotel");
        System.out.println("------------------------------------------------");
        System.out.printf("CUSTOMER NAME    ROOM TYPE         TOTAL ROOM    PRICE\n");
        System.out.println("------------------------------------------------");
        System.out.printf("%-15s %-15s %-15d $%d\n", customerName, roomTypes[roomChoice - 1], totalRooms, totalPrice);
        System.out.println("------------------------------------------------");

        // Ask to continue order
        System.out.print("Do you want to continue the order (Y/N)? ");
        char continueOrder = scanner.next().charAt(0);

        if (continueOrder == 'Y' || continueOrder == 'y') {
            System.out.println("Order confirmed!");
        } else {
            System.out.println("Order canceled.");
        }

        scanner.close();
    }
}

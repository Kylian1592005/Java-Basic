import java.util.Scanner;

abstract class Remote {
	public abstract void turnOn();
	public abstract void trunOff();
	public abstract void changeChannel(int channel);
}

class TVRemote extends Remote {
	private boolean power;
	private int channel;
	private String[] tvChannels = {"News", "Movies", "Cartoons", "Football", "Music"};

	public TVRemote() {
		this.power = false;
		this.channel = 0;
	}

	public void turnOn() {
		if(!power) {
			System.out.println("TV is now turn on.");
			power = true;
		} else {
			System.out.println("TV is already turn on.");
		}
	}

	public void trunOff() {
		if(power) {
			System.out.println("TV is now turn off.");
			power = false;
		} else {
			System.out.println("TV is already turn off.");
		}
	}


	public boolean getPower() {
		return power;
	}

	public void changeChannel(int channel) {
		if(channel > 0 && channel <= tvChannels.length) {
			System.out.println("\n\t" + tvChannels[channel-1].toUpperCase() + "\n");
		} else {
			System.out.println("Invalid channel!");
		}
	}
}

class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		TVRemote tv = new TVRemote();
		boolean exit = true;

		do {
			System.out.println("1- Turn on");
			System.out.println("2- Change channel");
			System.out.println("3- Turn off");
			System.out.println("4- Exit");

			System.out.print("choose an option[1-4]: ");
			int action = scanner.nextInt();

			line();


			switch(action) {
				case 1:
					tv.turnOn();
					break;

				case 2: 
					if(tv.getPower()) {
						System.out.print("choose channel[1-5]: ");
						int channel = scanner.nextInt();

						tv.changeChannel(channel);
					} else {
						System.out.println("TV is turned on first.");
					}
					break;	

				case 3:
					tv.trunOff();
					break;

				case 4:
					exit = false;
					System.out.println("Exiting system.");
					break;

				default:
					System.out.println("Invalid option!");	
			}

			line();

		} while(exit);
	}	

	public static void line() {
		for(int i=1; i<= 50; i++) {
			System.out.print("=");
		}
		System.out.print("\n\n");
	}
	
}
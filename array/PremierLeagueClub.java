class PremierLeagueClub {
	public static void main(String[] args) {
		
		String[] clubs = new String[3];

		clubs[0] = "Liverpool";
		clubs[1] = "Manchester United";
		clubs[2] = "Mancherster City";

		System.out.println("Clubs Size" + clubs.length);

		for(int i=0; i<clubs.length; i++) {
			System.out.println("clubs[" + i + "]: " + clubs[i]);
		}
	}

}


class ArrayInitialize {
	public static void main(String[] args) {
		
		String[] users = {"Alice", "Bob", "Charlie", "John Doe"};

		for(int i=0; i<users.length; i++) {
			System.out.println(users[i]);
		}

		for(int i=users.length-1; i>=0; i--) {
			System.out.println(users[i]);
		}


	}
}


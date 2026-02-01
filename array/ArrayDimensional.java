class ArrayDimensional {
	public static void main(String[] args) {
		
		// One-Dimensional Array
		//              0  1
		// int[] one = {5,10}
		int[] one = new int[2];

		one[0] = 5;
		one[1] = 10;

		// Two-Deimensional Array
		int [][] two = new int[3][2];

		two[0][0] = 30;
		two[0][1] = 40;

		two[1][0] = 90;
		two[1][1] = 80;

		two[2][0] = 100;
		two[2][1] = 100;

		System.out.println("Outer length: " + two.length);
		System.out.println("Inner length: " + two[0].length);

		for(int i=0; i<two.length; i++) {
			for(int j=0; j<two[i].length; j++) {
				System.out.print(two[i][j] + "\t");
			}

			System.out.print("\n");
		}


	}
}
class H {
	public static void main(String[] args) {
		for (int a=1; a<5; a++) {
			System.out.print(a +"\t");
		}
		System.out.print("\n");
		System.out.print("\n");


		for (int a=9; a>5; a--) {
			System.out.print(a +"\t");
		}
		System.out.print("\n");
		System.out.print("\n");


		for (int a=3; a<14; a++) {
			if (a%2 == 1)
				System.out.print(a +"\t");
		}
		System.out.print("\n");
		System.out.print("\n");


		for (int a=1; a<4; a++) {
			for (int b=1; b<5; b++) {
				System.out.print("*\t");
			}
			System.out.print("\n");
		}
		System.out.print("\n");
		System.out.print("\n");


		for (int a=1; a<5; a++) {
			for (int b=1; b<4; b++) {
				System.out.print(a + "\t");
			}
			System.out.print("\n");
		}
		System.out.print("\n");
		System.out.print("\n");


		for (int a=1; a<5; a++) {
			if (a%2==0) {
				for (int b=1; b<6; b++) {
				System.out.print(a + "\t");
				}		
			}
			System.out.print("\n");
		}
		System.out.print("\n");
		System.out.print("\n");


		for (int a=1; a<7; a++) {
			for (int b=1; b<7-a; b++) {
				System.out.print("*\t");

			}
			System.out.print("\n");
		}
	}
}


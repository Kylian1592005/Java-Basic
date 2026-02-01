class ArrayDemo {
	public static void main(String[] args) {
		
		int[] numbers = new int[5];

		System.out.println(numbers[0]);
		System.out.println(numbers[1]);
		System.out.println(numbers[2]);
		System.out.println(numbers[3]);
		System.out.println(numbers[4]);

		numbers[0] = 45;
		numbers[1] = 65;
		numbers[2] = 18;
		numbers[3] = 32;
		numbers[4] = 96;

		System.out.println("After Array....");
		System.out.println(numbers[0]);
		System.out.println(numbers[1]);
		System.out.println(numbers[2]);
		System.out.println(numbers[3]);
		System.out.println(numbers[4]);


	}
}
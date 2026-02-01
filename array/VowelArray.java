class VowelArray {
	public static void main(String[] args) {
		
		char[] vowels = new char[5];

		System.out.println("Array Length: " + vowels.length);

		vowels[0] = 'a';
		vowels[1] = 'e';
		vowels[2] = 'i';
		vowels[3] = 'o';
		vowels[4] = 'u';

		for (int i=0; i<5; i++) {
			System.out.println(vowels[i]);
		}
		
	}
} 
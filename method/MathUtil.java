class MathUtil {
	public static void main(String[] args) {
		System.out.println("MAX: " + max(4, 2));
		System.out.println("MIN: " + min(4, 2));
	}

	public static int min(int a, int b) {
		// return (a < b) ? a : b ;

		if (a < b)
			return a;
		else 
			return b;
	}

	public static int max(int a , int b) {
		// return (a > b) ? a : b ;

		if (a > b) 
			return a;
		 else 
			return b;
	}
}
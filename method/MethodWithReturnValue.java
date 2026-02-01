class MethodWithReturnValue {
	public static void main(String[] args) {
		int temp = getAge(20);
		System.out.println("Age: " + temp);

		String response = doYouLoveMe(true);
		System.out.println(response);
	}

	public static int getAge(int age) {
		return age;
	}

	public static String doYouLoveMe(boolean love) {
		if(love) 
			return "Yes, I love you.";
		else 
			return "No, I don't love you.";
	}
}
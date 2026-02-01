class MethodWithParameter {
	public static void main(String[] args) {
		//		(argument)
		hamburger("chicken");
		hamburger("cheese");
		add(5,6);
	}

	//							(parameter)
	public static void hamburger(String type) {
		System.out.println("Make with " + type);
	}

	public static void add(int a, int b) {
		System.out.println("Add: " +(a+b));
	}
}
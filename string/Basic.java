class Basic {
	public static void main(String[] args) {
	    // Built-In class
	    // Class ---> (static) ---> pro + meth()
		String msg = "  Hello World ";

		msg = msg.trim();

		System.out.println("STRING");
		System.out.println("Length: " + msg.length());
		System.out.println("Upper Case: " + msg.toUpperCase());
		System.out.println("Equals" + msg.equals("Hello World"));
		System.out.println("Starts With" + msg.startsWith("H"));
		System.out.println("Char At(index): " + msg.charAt(0));
		System.out.println("Index Of(char): " + msg.indexOf("H"));

		String name = "John".concat(" ").concat("Doe".toLowerCase());

		System.out.println(name);
	}
}
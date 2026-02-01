class student {
	// instance property
	String name;

	// instance method
	public void study() {
		System.out.println(name + " is studying.");
	}
}

class ClassObject {
	public static void main(String[] args) {
		Student student1 = new Student();

		// object.instanceVariable
		student1.name = "Alice";

		System.out.println(student1.name);

		// object.instanceMethod
		student1.study();
		
	}
}
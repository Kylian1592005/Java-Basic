class Student {
	// property
	int id;
	String name;

	public Student(int a, String b) {
		id = a;
		name = b;

	}

	public static void main(String[] args) {
		Student student1 = new Student(100, "Alice");

		System.out.println(student1.id);
		System.out.println(student1.name);
	}
}
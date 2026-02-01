package encapsulation;

class Student {
	private String name;
	private int age;

	public Student(String name, int age) {
		this.name = (name!=null && !name.isEmpty()) ? name : "unknown";
		this.age = (age>=10 && age<=40) ? age : 0;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public void setName(String name) {
		if(name!=null && !name.isEmpty())
			this.name = name;
		else 
			System.out.println("Invalid name");
	}

	public void setAge() {
		if(age>=10 && age<=40)
			this.age = age;
		else
			System.out.println("Invalid age");
	}
}

class Main {
	public static void main(String[] args) {
		Student student = new Student("Alice", 30);

		System.out.println("Before update name");
		System.out.println("\t" + student.getName());

		student.setName("Bob");

		System.out.println("After update name");
		System.out.println("\t" + student.getName());
	}
}
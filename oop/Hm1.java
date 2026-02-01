class Girl {
	String name;
	int age;
	String color;
	double height;

	public void Girlinfo() {
		System.out.println("\tName: " + name);
		System.out.println("\tAge: " + age);
		System.out.println("\tColor: " + color);
		System.out.println("\tHeight: " + height);
	}
}

class Hm1 {
	public static void main(String[] args) {
		Girl girl1 = new Girl();

		girl1.name = "She";
		girl1.age = 19;
		girl1.color ="white";
		girl1.height = 5.5;

		System.out.println("Girl-1");
		girl1.Girlinfo();
	}
}
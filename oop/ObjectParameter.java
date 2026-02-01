class User {
	private String name;

	public User(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}
}

class Objectparameter {
	public static void main(String[] args) {
		User user = new User("Alice");

		getObject(user);
	}

	public static void getObject(User u) {
		System.out.println(u.getName());
	}
}
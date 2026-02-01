class Object {
	String type = "instance property";

	public void abc() {
		System.out.println("instance method");
	}
 
	public static void main(String[] args) {
		ObjectType obj = new ObjectType();

		// call to a instance property
		System.out.println(obj.type);	

		// Call to a instance method
		obj.abc();
	}
}
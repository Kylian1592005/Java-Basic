class GrandFather {
	String grandProperty = "House";
}

class Father extends GrandFather {
	String fatherproperty = "Car";
}

class Son extends Father {
	String sonProperty = "Bike";
}

class MyInheritance {
	public static void main(String[] args) {
		Son son = new Son();

		System.out.println("PROPERTY");
		System.out.println("\tGrandFather: " + son.grandProperty);
		System.out.println("\tFather: " + son.fatherproperty);
		System.out.println("\tSon: " + son.sonProperty);
	}
}
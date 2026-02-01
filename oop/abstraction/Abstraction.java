abstract class Area {
	public abstract void calculateArea();
}

class Circle extends Area {
	final double PI = Math.PI;
	int radius;

	public void calculateArea() {
		double area = PI * radius * radius;

		System.out.println("Circle area: " + area);
	}
}

class Triangle extends Area {
	int height;
	int base;

	public void calculateArea() {
		double area = 0.5 * base * height;

		System.out.println("Triangle area: " + area);
	}
}

class Rectangle extends Area {
	int width;
	int length;

	public void calculateArea() {
		double area = length * width;

		System.out.println("Rectangle area: " + area);
	}
}


class Abstraction {
	public static void main(String[] args) {
		Circle circle = new Circle();
		circle.radius = 2;
		circle.calculateArea();

		Triangle triangel = new Triangle();
		triangel.base = 3;
		triangel.height = 10;
		triangel.calculateArea();

		Rectangle rectangle = new Rectangle();
		rectangle.length = 5;
		rectangle.width = 6;
		rectangle.calculateArea();


	}
}
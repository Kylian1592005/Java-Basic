package method;

class Book {
	public static void main(String[] args) {
		System.out.println("Book-1");
		book("JavaScript", "Sir Ei Mg", 1500);

		System.out.println("Book-2");
		book("Python", "Sir Ei Mg", 5000);
		
	}

	public static void book(String title, String author, double price) {
		System.out.println("\tTitle: " + title);
		System.out.println("\tAuthor: " + author);
		System.out.println("\tPrice: " + price);
	}
}
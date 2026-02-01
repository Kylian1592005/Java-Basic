class Book {
	String title;
	String author;
	double price;

	public void bookInfo() {
		System.out.println("\tTitle: " + title);
		System.out.println("\tAuthor: " + author);
		System.out.println("\tPrice: " + price);
	}

	public static void main(String[] args) {
		/*
			Book (class)
			# a blueprint/design/template

			Objects
			# an instance(create) of a class
		*/
		Book book1 = new Book();

		book1.title = "Java";
		book1.author = "James Gosling";
		book1.price = 100;

		System.out.println("BOOk-1");
		book1.bookInfo();	
	}
}
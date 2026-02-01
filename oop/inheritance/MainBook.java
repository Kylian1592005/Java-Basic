package inheritance;

class Book {
	private String title;
	private String author;
	private double price;

	public Book(String title, String author, double price) {
		this.title = title;
		this.author = author;
		this.price = price;
	}

	public String info() {
		return "\tTitle: " + title +
				"\n\tAuthor: " + author +
				"\n\tPrice: $" + price;
	}
}
	
class EBook extends Book {
	private double filesize;
	private String downloadLink;

	public EBook(String title, String author, double price, double  filesize, String downloadLink) {
		super(title, author, price);

		this.filesize = filesize;
		this.downloadLink = downloadLink;
	}

	public String info() {
		return super.info() + "\n" +
				"\tFile size: " + filesize + "mb" +
				"\n\tDownload link: " + downloadLink;
	}
}

class MainBook {
	public static void main(String[] args) {
		Book book = new Book("Java", "James Gosling", 120);

		// System.out.println("BOOK");
		// System.out.println(book.info());

		Book ebook1 = new EBook("JavaScript", "Sir Ei Maung", 40, 10.12, "www.eimaung.com");
		Book ebook2 = new EBook("Bootsrtap", "Sir Ei Maung", 10, 2.34, "www.eimaung.com");

		// System.out.println("EBook-1");
		// System.out.println(ebook1.info());

		// System.out.println("EBook-2");
		// System.out.println(ebook2.info());

		Book[] books = {book, ebook1, ebook2};

		// for(int i=0; i<books.length; i++) {
		// 	System.out.println(books[i].info());
		// 	System.out.println("\n");
		// }

		System.out.println(books[0].info());
		System.out.println(books[1].info());
		System.out.println(books[2].info());

	}
}
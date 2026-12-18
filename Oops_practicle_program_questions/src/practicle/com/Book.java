package practicle.com;

public class Book {

	private int bookId;
	private String bookName;
	private String authorName;
	private boolean available;
	
	public Book(int bookId,String bookName, String authorName) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.available = true;
	}
	
	void issueBook() {
		if(available) {
			available = false;
			System.out.println("book issued successfully....!");
		} else {
			System.out.println("book is already issued");
		}
		
		
	}

	 void returnBook() {
		  if (!available) {
	            available = true;
	            System.out.println("Book returned successfully.");
	        } else {
	            System.out.println("Book is already available.");
	        }
	}
	 
	 
	 void displayBookDetails() {
	        System.out.println("\n--- Book Details ---");
	        System.out.println("Book ID: " + bookId);
	        System.out.println("Book Name: " + bookName);
	        System.out.println("Author Name: " + authorName);
	        System.out.println("Availability: "
	                + (available ? "Available" : "Issued"));
	    }

	 
	 
	
	
}

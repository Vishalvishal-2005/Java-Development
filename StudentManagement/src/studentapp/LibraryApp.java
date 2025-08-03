package studentapp;
import java.util.*;
class Book{
	String BookName;
	String Author;
	String isbn;
	Book(String BookName,String Author,String isbn){
		this.BookName=BookName;
		this.Author=Author;
		this.isbn=isbn;
	}
	public String getisbn(){
		return isbn;
	}
	void DisplayInfo() {
		System.out.println("Book Name: "+BookName);
		System.out.println("Author Name: "+Author);
		System.out.println("isbn: "+isbn);
	}
}
class Library{
	private static List<Book>books=new ArrayList<>();
	private static Scanner sc=new Scanner(System.in);
	public void addBook(Book b) {
		books.add(b);
		System.out.println("Book Detail added Successfully");
	}
	public void DisplayBooks() {
		if(books.isEmpty()) {
			System.out.println("No Books Available");
		}
		else {
			for(Book b:books) {
				b.DisplayInfo();
				System.out.println("----------------------");
			}
		}
	}
	public void Searchisbn(String s) {
	    for (Book b : books) {
	        if (b.getisbn().equals(s)) {
	            System.out.println("Book Found");
	            b.DisplayInfo();
	            return;
	        }
	    }
	    System.out.println("Book Not Found");
	}

}
public class LibraryApp{
	private static Library library=new Library();
	private static Scanner sc=new Scanner(System.in);
	public static void main(String args[]) {
		int choice;
		do {
			System.out.println("1.Add Books");
			System.out.println("2.Display Books");
			System.out.println("3.Search by isbn");
			System.out.println("4.Exiting the Program");
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:
				addBook();
				break;
			case 2:
				library.DisplayBooks();
				break;
			case 3:
				Searchisbn();
				break;
			case 4:
				System.out.println("Exiting from the Program");
				break;
			default:
				System.out.println("Invalid Choice");
			}
		}while(choice!=4);
	}
	public static void addBook() {
		System.out.println("Enter the BookName: ");
		String BookName=sc.nextLine();
		System.out.println("Enter the Author: ");
		String Author=sc.nextLine();
		System.out.println("Enter the isbn: ");
		String isbn=sc.nextLine();
		Book b=new Book(BookName,Author,isbn);
		library.addBook(b);
	}
	public static void Searchisbn() {
		System.out.println("Enter the isbn to Search: ");

		String st=sc.nextLine();
		library.Searchisbn(st);
		
	}
}

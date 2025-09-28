import java.util.Scanner;

class Book {
	String title, author;	//필드
	public Book(String title, String author) {	//매개변수
		this.title = title;
		this.author = author;
	}
}

public class BookArray {

	public static void main(String[] args) {
		Book book[] = new Book[2];
		
		Scanner sc = new Scanner(System.in);
		for(int i=0; i < book.length; i++) {
			System.out.print("제목>>");
			String title = sc.nextLine();	//지역변수
			System.out.print("저자>>");
			String author = sc.nextLine();
			
			book[i] = new Book(title, author);
		}
		
		for(int i=0; i < book.length; i++)
			System.out.println(" " + book[i].title + "," + book[i].author);
		
		sc.close();
	}
}

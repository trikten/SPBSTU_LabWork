package labJ110.part2;
import labJ110.ExceptionHandler;

public class Book {
	private String title;
	private Publisher publisher;
	private int year;
	private String[] authors;
	ExceptionHandler obj = new ExceptionHandler();
	
	public Book(String title, int year, Publisher publisher) {
		setTitle(title);
		setYear(year);
		setPublisher(publisher);
		authors = null;
	}
	
	public Book(String title, String author, int year, Publisher publisher) {
		setTitle(title);
		authors = new String[1];
		setYear(year);
		setPublisher(publisher);
	}
	
	public Book(String title, String[] author, int year, Publisher publisher) {
		setTitle(title);
		this.authors = author;
		setYear(year);
		setPublisher(publisher);
	}
	
	
	public String getTitle() {
		return title;
	}
	public Publisher getPublisher() {
		return publisher;
	}
	public int getYear() {
		return year;
	}
	public String[] getAuthors() {
		return authors;
	}
	
	public int getAuthorsCount() {
		if (authors == null) {
			return 0;
		} else {
			int amount = 0;
			for ( ;amount<authors.length;amount++) {
			} return amount;
		}
	}
	public String getAuthor(int index) {
		try {
			return authors[index];
		} catch ( IndexOutOfBoundsException e) {
			return "За пределами массива!";
		}
	}
	public void setTitle(String title) {
		try {
		obj.ifIllegalArgumentException(title);
		this.title = title;
		} catch (IllegalArgumentException e) {
			System.out.println("Название не может быть пустым!");
		}
	}
	public void setPublisher(Publisher publisher) {
		try {
			obj.ifIllegalArgumentException(publisher);
			this.publisher = publisher;
		} catch (IllegalArgumentException e) {
			System.out.println("Издатель не может быть null!");
		}
	}
	public void setYear(int year) {
		try {
			obj.ifIllegalArgumentException(year);
			this.year= year;
		} catch (IllegalArgumentException e) {
			System.out.println("Год не может быть меньше или равным 0!");
		}
		}
	public void setAuthor (String author) {
		
	}
	@Override
	public String toString() {
		return "["+title+"] "+year;
	}
	
	}

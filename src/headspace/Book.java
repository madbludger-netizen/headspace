package headspace;

public class Book {
	private int bookId;
	private String title;
	private String author;
	private String genre;
	private int pageCount;
	private String status;
	private int rating;

	public Book(String title, String author, String genre, int pageCount, String status, int rating)
{
		this.title = title;
		this.author = author;
		this.genre = genre;
		this.pageCount = pageCount;
		this.status = status;
		this.rating = rating;
	}
	
		public Book() {
			
		}
		
		public int getBookId() { return bookId; }
		public void setBookId(int bookId) { this.bookId = bookId; }
		
		public String getTitle() { return title; }
		public void setTitle(String title) { this.title = title; }
		
		public String getAuthor() { return author; }
		public void setAuthor(String author) { this.author = author; }
		
		public String getGenre() { return genre; }
		public void setGenre(String genre) { this.genre = genre; }
		
		public int getPageCount() { return pageCount; }
		public void setPageCount(int pageCount) { this.pageCount = pageCount; }
		
		public String getStatus() { return status; }
		public void setStatus(String status) { this.status = status; }
		
		public Integer getRating() { return rating; }
		public void setRating(int rating) { this.rating = rating; }
		
}
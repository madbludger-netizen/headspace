package headspace;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BookDAO {
	

	public void addBook(Book book) {
		String sql = "INSERT INTO book (title, author, genre, page_count, status, rating) VALUES (?, ?, ?, ?, ?, ?)";
		
		try (Connection conn = DatabaseConnector.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)){
			
			pstmt.setString(1, book.getTitle());
			pstmt.setString(2, book.getAuthor());
			pstmt.setString(3, book.getGenre());
			pstmt.setInt(4,  book.getPageCount());
			pstmt.setString(5, book.getStatus());
			pstmt.setInt(6,  book.getRating());
			
			pstmt.executeUpdate();
			System.out.println("Book saved to databse sccessfully");
			
		}catch (SQLException e) {
			System.out.println("Error saving book to database.");
			e.printStackTrace();
		}
		
	}
	
	public ObservableList<Book> getAllBooks() {
		ObservableList<Book> bookList = FXCollections.observableArrayList();
		String sql = "SELECT * FROM book";
		
		try (Connection conn = DatabaseConnector.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery()) {
			
			while (rs.next()) {
				Book book = new Book();
				book.setBookId(rs.getInt("book_id"));
				book.setTitle(rs.getString("title"));
				book.setAuthor(rs.getString("author"));
				book.setGenre(rs.getString("genre"));
				book.setPageCount(rs.getInt("page_count"));
				book.setStatus(rs.getString("status"));
				book.setRating(rs.getInt("rating"));
				
				bookList.add(book);
			}
			System.out.println("Datatbase returned " + bookList.size() + "books.");
		
		} catch (SQLException e) {
			System.out.println("Error retriving books.");
			e.printStackTrace();
		}
		return bookList;
	}
	
	
	public void deleteBook(int bookId) {
		String sql = "DELETE FROM book WHERE book_id = ?";
		
		try(Connection conn = DatabaseConnector.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setInt(1, bookId);
			pstmt.executeUpdate();
			System.out.println("Book deleted from database.");
			
			
		} catch (SQLException e) {
			System.out.println("Error deleting book.");
			e.printStackTrace();
		}
	}
	
	
	public void markAsRead(int bookId) {
		String sql = "UPDATE book SET status = 'Finished' WHERE book_id = ?";
		
		try (Connection conn = DatabaseConnector.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setInt(1,  bookId);
			pstmt.executeUpdate();
			System.out.println("Book marked Finished.");
			
		} catch (SQLException e) {
			System.out.println("error updating book status.");
			e.printStackTrace();
		
			
		}
	}
	
	
	public static void main(String[] args) {
		BookDAO dao = new BookDAO();
		
		//Test 1: Add a book
		Book testBook = new Book("The Silent Patient", "Alex Michaelides", "Thriller", 352, "Reading", 4);
		
		//dao.addBook(testBook);
		
		//Test 2: Try- to retrieve books
		System.out.println("Total books found: " + dao.getAllBooks().size());

	}
}
	
	




package headspace;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class AnnotationDAO {
	
	public void addAnnotation(Annotation annotation) {
		String sql = "insert INTO annotation (book_id, note_text, page_number) VALUES (?, ?, ?)";
		
		try (Connection conn = DatabaseConnector.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setInt(1, annotation.getBookId());
			pstmt.setString(2, annotation.getNoteText());
			pstmt.setInt(3,  annotation.getPageNumber());
			
			pstmt. executeUpdate();
			System.out.println("Annotation saved to database.");
			
		} catch (SQLException e) {
			System.out.println("Error saving annotation.");
			e.printStackTrace();
		}
	}
	
	public ObservableList<Annotation> getAnnotationsByBook(int bookId) {
		ObservableList<Annotation> list = FXCollections.observableArrayList();
		String sql = "SELECT * FROM annotation WHERE book_id = ?";
		
		try (Connection conn = DatabaseConnector.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setInt(1, bookId);
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				Annotation note = new Annotation();
				note.setNoteId(rs.getInt("note_id"));
				note.setBookId(rs.getInt("book_id"));
				note.setNoteText(rs.getString("note_text"));
				note.setPageNumber(rs.getInt("page_number"));
				list.add(note);
			}
			
		} catch (SQLException e) {
			System.out.println("Error retriving annotations.");
			e.printStackTrace();
		}
		
		return list;
	}
	
	public void updateAnnotation(Annotation annotation) {
		String sql = "UPDATE annotation SET note_text = ?, page_number = ? WHERE note_id = ?";
		
		try(Connection conn = DatabaseConnector.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setString(1, annotation.getNoteText());
			pstmt.setInt(2, annotation.getPageNumber());
			pstmt.setInt(3, annotation.getNoteId());
			
			pstmt.executeUpdate();
			System.out.println("Annotation updated.");
			
		} catch (SQLException e) {
			System.out.println("Error updating annotation.");
			e.printStackTrace();
		}
	}

}

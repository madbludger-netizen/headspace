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

}

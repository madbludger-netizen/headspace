package headspace;


import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class ViewNotesView {
	
	private Book book;
	
	public ViewNotesView(Book book) {
		this.book = book;
	}
	
	public void show() {
		Stage stage = new Stage();
		stage.setTitle("Notes for: " + book.getTitle());
		
		ListView<String> notesList = new ListView<>();
		
		AnnotationDAO dao = new AnnotationDAO();
		ObservableList<Annotation> annotations = dao.getAnnotationsByBook(book.getBookId());
		
		for(Annotation note : annotations) {
			String display = "Page" + note.getPageNumber() + ": " + note.getNoteText();
			notesList.getItems().add(display);
		}
		
		if (notesList.getItems().isEmpty()) {
			notesList.getItems().add("No notes yet for this book.");
		}
		
		Button closeBtn = new Button("Close");
		closeBtn.setOnAction(e -> stage.close());
		
		VBox root = new VBox(10);
		root.setPadding(new Insets(15));
		root.getChildren().addAll(notesList, closeBtn);
		
		Scene scene = new Scene(root, 500, 300);
		stage.setScene(scene);
		stage.show();
	}

}

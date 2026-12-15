package headspace;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AddNoteView {
	private Book book;
	
	public AddNoteView(Book book) {
		this.book = book;
	}
	
	public void show() {
		Stage stage = new Stage();
		stage.setTitle("Add Note for: " + book.getTitle());
		
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setVgap(10);
		grid.setHgap(10);
		
		TextField pageField = new TextField();
		TextArea noteArea = new TextArea();
		noteArea.setPrefHeight(100);
		
		Button saveBtn = new Button("Save Note");
		
		grid.add(new Label("Page Number:"), 0, 0);
		grid.add(pageField, 1, 0);
		
		grid.add(new Label("Note / Summary:"), 0, 1);
		grid.add(noteArea, 1, 1);
		
		grid.add(saveBtn, 1, 2);
		
		saveBtn.setOnAction(e -> {
			try {
				int pageNumber = Integer.parseInt(pageField.getText());
				String noteText = noteArea.getText();
				
				Annotation newNote = new Annotation(book.getBookId(), noteText, pageNumber);
				
				AnnotationDAO dao = new AnnotationDAO();
				dao.addAnnotation(newNote);
				
				Alert success = new Alert(Alert.AlertType.INFORMATION);
				success.setTitle("Success");
				success.setHeaderText(null);
				success.setContentText("Note saved successfully for " + book.getTitle() + "!");
				success.showAndWait();
				
				stage.close();
				
			} catch (NumberFormatException ex) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Invalid Input");
				alert.setHeaderText(null);
				alert.setContentText("Page Number must be a number!");
				alert.showAndWait();
			}
		});
		
		Scene scene = new Scene(grid, 400, 250);
		stage.setScene(scene);
		stage.show();
		
	}

}

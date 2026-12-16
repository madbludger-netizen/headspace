package headspace;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Stage;

public class AddNoteView {
	
	private Book book;
	
	public AddNoteView(Book book) {
		this.book = book;
	}
	
	public void show() {
		Stage stage = new Stage();
		stage.setTitle("Add Note - " + book.getTitle());
		
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(40, 60, 40, 40));
		grid.setVgap(10);
		grid.setHgap(15);
		
		
		ColumnConstraints labelCol = new ColumnConstraints();
		labelCol.setMinWidth(150);
		labelCol.setPrefWidth(150);
		
		
		ColumnConstraints inputCol = new ColumnConstraints();
		inputCol.setHgrow(Priority.ALWAYS);
		inputCol.setFillWidth(true);
		
		grid.getColumnConstraints().addAll(labelCol, inputCol);
		
		
		RowConstraints row0 = new RowConstraints();
		RowConstraints row1 = new RowConstraints();
		row1.setVgrow(Priority.ALWAYS);
		RowConstraints row2 = new RowConstraints();
		
		grid.getRowConstraints().addAll(row0, row1, row2);
		
		TextField pageField = new TextField();
		pageField.setPromptText("e.g., 45");
		
		TextArea noteField = new TextArea();
		noteField.setWrapText(true);
		noteField.setPromptText("Write your notes or summary here...");
		noteField.setPrefHeight(600);
		
		Button saveBtn = new Button("Save Note");
		
		grid.add(new Label("Page Number:"), 0, 0);
		grid.add(pageField, 1, 0);
		
		grid.add(new Label("Note / Summary:"), 0, 1);
		grid.add(noteField, 1, 1);
		
		grid.add(saveBtn, 1, 2);
		
		saveBtn.setOnAction(e -> {
			try {
				int pageNumber = Integer.parseInt(pageField.getText());
				String noteText = noteField.getText();
				
				Annotation note = new Annotation(book.getBookId(), noteText, pageNumber);
				
				AnnotationDAO dao = new AnnotationDAO();
				dao.addAnnotation(note);
				
				Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
				successAlert.setTitle("Success");
				successAlert.setHeaderText(null);
				successAlert.setContentText("Note saved successfully!");
				successAlert.showAndWait();
				
				stage.close();
				
			} catch (NumberFormatException ex) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Invalid Input");
				alert.setHeaderText(null);
				alert.setContentText("Page Number must be a number!");
				alert.showAndWait();
			}
		});
		
		Scene scene = new Scene(grid, 800, 700);
		stage.setScene(scene);
		stage.setMaximized(true);
		stage.show();
	}
}
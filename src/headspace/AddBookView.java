package headspace;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AddBookView {
		Button refreshBtn;
	
	public AddBookView(Button fred) {
		refreshBtn = fred;
	}
	
	public void show() {
		Stage stage = new Stage();
		stage.setTitle("Add New Book");

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setVgap(10);
		grid.setHgap(10);

		TextField titleField = new TextField();
		TextField authorField = new TextField();
		TextField genreField = new TextField();
		TextField pageCountField = new TextField();
		TextField statusField = new TextField();
		TextField ratingField = new TextField();

		Button saveBtn = new Button("Save Book");

		grid.add(new Label("Title:"), 0, 0);
		grid.add(titleField, 1, 0);

		grid.add(new Label("Author:"), 0, 1);
		grid.add(authorField, 1, 1);

		grid.add(new Label("Genre:"), 0, 2);
		grid.add(genreField, 1, 2);

		grid.add(new Label("Page Count:"), 0, 3);
		grid.add(pageCountField, 1, 3);

		grid.add(new Label("Status (TBR/Reading/Finished):"), 0, 4);
		grid.add(statusField, 1, 4);

		grid.add(new Label("Rating (1-5):"), 0, 5);
		grid.add(ratingField, 1, 5);

		grid.add(saveBtn, 1, 6);

		saveBtn.setOnAction(e -> {
			try {

				String title = titleField.getText();
				String author = authorField.getText();
				String genre = genreField.getText();
				String status = statusField.getText();

				int pageCount = Integer.parseInt(pageCountField.getText());
				int rating = Integer.parseInt(ratingField.getText());

				Book newBook = new Book(title, author, genre, pageCount, status, rating);

				BookDAO dao = new BookDAO();
				dao.addBook(newBook);
				refreshBtn.fire();

				stage.close();

				System.out.println("Book added successfully!");

			} catch (NumberFormatException ex) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Invalid Input");
				alert.setHeaderText(null);
				alert.setContentText("Page Count and Rating must be numbers!");
				alert.showAndWait();

			}
		});

		Scene scene = new Scene(grid, 350, 350);
		stage.setScene(scene);
		stage.show();

	}
}

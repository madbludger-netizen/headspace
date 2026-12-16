package headspace;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

public class MainApp extends Application {
	
	private TableView<Book> tableView = new TableView<>();
	
	@Override
	public void start(Stage primaryStage) {
		
		
		TableColumn<Book, String> titleCol = new TableColumn<>("Title");
		titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
		
		TableColumn<Book, String> authorCol = new TableColumn<>("Author");
		authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
		
		TableColumn<Book, String> statusCol = new TableColumn<>("Status");
		statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
		
		TableColumn<Book, String> ratingCol = new TableColumn<>("Rating");
		ratingCol.setCellValueFactory(new PropertyValueFactory<>("rating"));
		
		tableView.getColumns().addAll(titleCol, authorCol, statusCol, ratingCol);
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		
		
		Button refreshBtn = new Button("Refresh Library");
			refreshBtn.setOnAction(e -> {
			
			loadLibraryData();
		});
		
		
		Button addBtn = new Button("+ Add Book");
			addBtn.setOnAction(e -> {
			AddBookView addView = new AddBookView(refreshBtn);
			addView.show();
		});
		
		
		Button deleteBtn = new Button("Delete Selected");
			deleteBtn.setOnAction(e -> {
				Book selectedBook = tableView.getSelectionModel().getSelectedItem();
				
				if(selectedBook != null) {
					BookDAO dao = new BookDAO();
					dao.deleteBook(selectedBook.getBookId());
					
					loadLibraryData();
				} else {
							Alert alert = new Alert(Alert.AlertType.WARNING);
							alert.setTitle("No Book Selected");
							alert.setHeaderText(null); alert.setContentText("Please click on a book in the table first!");
							alert.showAndWait();
				}
			});
			
			Button markReadBtn = new Button("Mark as Read");
			markReadBtn.setOnAction(e -> {
				Book selectedBook = tableView.getSelectionModel().getSelectedItem();
				
				if (selectedBook != null) {
					BookDAO dao = new BookDAO();
					dao.markAsRead(selectedBook.getBookId());
					
					refreshBtn.fire();
					
					Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
					successAlert.setTitle("Success");
					successAlert.setHeaderText(null);
					successAlert.setContentText(selectedBook.getTitle() + "has been marked as Finished!");
					successAlert.showAndWait();
					
				} else {
					Alert alert = new Alert(Alert.AlertType.WARNING);
					alert.setTitle("No Book Selected");
					alert.setHeaderText(null);
					alert.setContentText("Please click on a book in the table first!");
					alert.showAndWait();
				}
			});
			
			
			Button notesBtn = new Button("Add Notes / Summary");
			notesBtn.setOnAction(e -> {
				Book selectedBook = tableView.getSelectionModel().getSelectedItem();
				
				if (selectedBook != null) {
					AddNoteView noteView = new AddNoteView(selectedBook);
					noteView.show();
				} else {
					Alert alert = new Alert(Alert.AlertType.WARNING);
					alert.setTitle("No Book Selected");
					alert.setHeaderText(null);
					alert.setContentText("Please click on a book in the table first!");
					alert.showAndWait();
				}
			});
			
			Button viewNotesBtn = new Button("View Notes");
			viewNotesBtn.setOnAction(e -> {
				Book selectedBook = tableView.getSelectionModel().getSelectedItem();
				
				if (selectedBook !=null) {
					ViewNotesView view = new ViewNotesView(selectedBook);
					view.show();
				} else {
					Alert alert = new Alert(Alert.AlertType.WARNING);
					alert.setTitle("No Book Selected");
					alert.setHeaderText(null);
					alert.setContentText("Please click on a book in the table first to view notes!");
					alert.showAndWait();
				}
			});
			
		
		VBox root = new VBox(10);
		root.getChildren().addAll(addBtn, deleteBtn, markReadBtn, notesBtn, viewNotesBtn, tableView);
		root.setStyle("-fx-padding: 20;");
		
		
		loadLibraryData();
		
		
		Scene scene = new Scene(root, 800, 600);
		primaryStage.setTitle("HeadSpace - My Library");
		primaryStage.setScene(scene);
		primaryStage.setMaximized(true);
		primaryStage.show();
	}
	
	
	private void loadLibraryData() {
		BookDAO dao = new BookDAO();
		ObservableList<Book> books = dao.getAllBooks();
		tableView.setItems(books);
		System.out.println("UI Updated: Loaded " + books.size() + " books into the table.");
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
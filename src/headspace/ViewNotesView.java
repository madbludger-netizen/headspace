package headspace;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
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

        
        ListView<Annotation> notesList = new ListView<>();

        AnnotationDAO dao = new AnnotationDAO();
        ObservableList<Annotation> annotations = dao.getAnnotationsByBook(book.getBookId());
        notesList.setItems(annotations);


        notesList.setCellFactory(param -> new javafx.scene.control.ListCell<Annotation>() {
            @Override
            protected void updateItem(Annotation note, boolean empty) {
                super.updateItem(note, empty);
                if (empty || note == null) {
                    setText(null);
                } else {
                    setText("Page " + note.getPageNumber() + ": " + note.getNoteText());
                }
            }
        });

        Button editBtn = new Button("Edit Selected Note");
        editBtn.setOnAction(e -> {
            Annotation selectedNote = notesList.getSelectionModel().getSelectedItem();
            if (selectedNote != null) {
            
                EditNoteView editView = new EditNoteView(selectedNote, () -> {
                   
                    notesList.setItems(dao.getAnnotationsByBook(book.getBookId()));
                });
                editView.show();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("No Note Selected");
                alert.setContentText("Please click on a note to edit!");
                alert.showAndWait();
            }
        });

        Button closeBtn = new Button("Close");
        closeBtn.setOnAction(e -> stage.close());

        HBox buttonRow = new HBox(10, editBtn, closeBtn);
        
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(notesList, buttonRow);

        Scene scene = new Scene(root, 500, 300);
        stage.setScene(scene);
        stage.show();
    }
}
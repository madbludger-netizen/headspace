package headspace;

public class Annotation {

	private int noteId;
	private int bookId;
	private String noteText;
	private int pageNumber;

	public Annotation(int bookId, String noteText, int pageNumber) {
		this.bookId = bookId;
		this.noteText = noteText;
		this.pageNumber = pageNumber;
	}

	public Annotation() {

	}

	public int getNoteId() {
		return noteId;
	}

	public void setNoteId(int noteId) {
		this.noteId = noteId;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getNoteText() {
		return noteText;
	}

	public void setNoteText(String noteText) {
		this.noteText = noteText;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

}

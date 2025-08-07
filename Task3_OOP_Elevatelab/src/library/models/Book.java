package library.models;

public class Book {
	private String title;
	private String Author;
	private boolean isIssued;
	
	
	Book(String title,String Author,boolean isIssued)
	{
		this.title=title;
		this.Author=Author;
		this.isIssued=isIssued;
		
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getAuthor() {
		return Author;
	}


	public void setAuthor(String author) {
		Author = author;
	}


	public boolean getIsIssued() {
		return isIssued;
	}


	public void setIsIssued(boolean isIssued) {
		this.isIssued = isIssued;
	}


	@Override
	public String toString() {
		return "Book [title=" + title + ", Author=" + Author + ", isIssued=" + isIssued + "]";
	}
	
	

}

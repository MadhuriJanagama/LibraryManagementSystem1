package model;

public class Book {
	 private int book_id;
	 private String title;
	 private String author;
	 private String category;
	 private int quantity;
	 public Book() {
	    }

	    public Book(int book_id, String title, String author, String category, int quantity) {
	        this.book_id = book_id;
	        this.title = title;
	        this.author = author;
	        this.category = category;
	        this.quantity = quantity;
	    }

	    public int getBook_id() {
	        return book_id;
	    }

	    public void setBookId(int book_id) {
	        this.book_id = book_id;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public void setTitle(String title) {
	        this.title = title;
	    }

	    public String getAuthor() {
	        return author;
	    }

	    public void setAuthor(String author) {
	        this.author = author;
	    }

	    public String getCategory() {
	        return category;
	    }
	        public void setCategory(String category) {
	            this.category = category;
	        }

	        public int getQuantity() {
	            return quantity;
	        }

	        public void setQuantity(int quantity) {
	            this.quantity = quantity;
	        }
}

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import db.DatabaseConnection;
import model.Book;

public class BookDAO {
                            //ADD(INSERT)
    public void addBook(Book book) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO books(title, author, category, quantity) VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Added Successfully");
            } else {
                System.out.println("Book Not Added");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();}
        }
    
//                                 	VIEW(READ)
	public void viewBooks() {

	    try {

	        Connection con = DatabaseConnection.getConnection();

	        Statement st = con.createStatement();

	        ResultSet rs = st.executeQuery("SELECT * FROM books");
	        System.out.println("------------------------------------------------------------------------------------------------------------");
	        	System.out.printf("| %-10s | %-25s | %-25s | %-20s | %-10s |%n",
	        	        "Book ID", "Title", "Author", "Category", "Quantity");
	        	System.out.println("-------------------------------------------------------------------------------------------------------");
	        	while(rs.next()) {
	        	System.out.printf(" |%-10d | %-30s | %-25s | %-25s | %-10d |%n",
	                rs.getInt("book_id"),
	                rs.getString("title"), 
	                rs.getString("author"),
	                rs.getString("category"), 
	                rs.getInt("quantity")
	            );

	        }

	        con.close();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	}
//	 Update Book
	public void updateBook(Book book) {

	    try {

	        Connection con = DatabaseConnection.getConnection();

	        String sql = "UPDATE books SET title=?, author=?, category=?, quantity=? WHERE book_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        
	        ps.setString(1, book.getTitle());
	        ps.setString(2, book.getAuthor());
	        ps.setString(3, book.getCategory());
	        ps.setInt(4, book.getQuantity());
	        ps.setInt(5, book.getBook_id());
	        

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Book Updated Successfully");
	        } else {
	            System.out.println("Book ID Not Found");
	        }

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	// Delete Book
	public void deleteBook(int bookId) {

	    try {

	        Connection con = DatabaseConnection.getConnection();

	        String sql = "DELETE FROM books WHERE book_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, bookId);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Book Deleted Successfully");
	        } else {
	            System.out.println("Book ID Not Found");
	        }

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
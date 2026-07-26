package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DatabaseConnection;

public class TransactionDAO {

	
                  //borrowbook                     	
    public void borrowBook(int bookId, int userId) {

        Connection con = null;

        try {

            con = DatabaseConnection.getConnection();

            // Start Transaction
            con.setAutoCommit(false);

            // Check Book Quantity
            String checkSql = "SELECT quantity FROM books WHERE book_id=?";

            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, bookId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                int quantity = rs.getInt("quantity");

                if (quantity > 0) {

                    // Reduce Quantity
                    String updateSql = "UPDATE books SET quantity=quantity-1 WHERE book_id=?";

                    PreparedStatement updatePs = con.prepareStatement(updateSql);
                    updatePs.setInt(1, bookId);
                    updatePs.executeUpdate();

                    // Insert Transaction
                    String insertSql = "INSERT INTO transactions(book_id,user_id,issue_date,status) VALUES(?,?,CURDATE(),'Borrowed')";

                    PreparedStatement insertPs = con.prepareStatement(insertSql);

                    insertPs.setInt(1, bookId);
                    insertPs.setInt(2, userId);

                    insertPs.executeUpdate();

                    con.commit();

                    System.out.println("Book Borrowed Successfully");

                    updatePs.close();
                    insertPs.close();

                } else {

                    System.out.println("Book Not Available");

                    con.rollback();
                }

            } else {

                System.out.println("Book ID Not Found");

                con.rollback();
            }

            rs.close();
            checkPs.close();
            con.close();

        } catch (Exception e) {

            try {
                if (con != null)
                    con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
  }
 // Return Book
    public void returnBook(int transactionId) {

        Connection con = null;

        try {

            con = DatabaseConnection.getConnection();

            // Start Transaction
            con.setAutoCommit(false);

            // Get Book ID
            String selectSql = "SELECT book_id FROM transactions WHERE transaction_id=? AND status='Borrowed'";

            PreparedStatement selectPs = con.prepareStatement(selectSql);
            selectPs.setInt(1, transactionId);

            ResultSet rs = selectPs.executeQuery();

            if (rs.next()) {

                int bookId = rs.getInt("book_id");

                // Update Transaction
                String updateTransaction = "UPDATE transactions SET return_date=CURDATE(), status='Returned' WHERE transaction_id=?";

                PreparedStatement updatePs = con.prepareStatement(updateTransaction);
                updatePs.setInt(1, transactionId);

                updatePs.executeUpdate();

                // Increase Book Quantity
                String updateBook = "UPDATE books SET quantity=quantity+1 WHERE book_id=?";

                PreparedStatement bookPs = con.prepareStatement(updateBook);
                bookPs.setInt(1, bookId);

                bookPs.executeUpdate();

                con.commit();

                System.out.println("Book Returned Successfully");

                updatePs.close();
                bookPs.close();

            } else {

                System.out.println("Invalid Transaction ID or Book Already Returned");

                con.rollback();
            }

            rs.close();
            selectPs.close();
            con.close();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }
}
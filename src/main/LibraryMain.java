package main;

import java.util.Scanner;

import dao.BookDAO;
import dao.TransactionDAO;
import dao.UserDAO;
import model.Book;
import model.User;

public class LibraryMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO bookDAO = new BookDAO();
        UserDAO userDAO = new UserDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        while (true) {

            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Add User");
            System.out.println("6. View Users");
            System.out.println("7. Borrow Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:

                Book book = new Book();

                System.out.print("Enter Title: ");
                book.setTitle(sc.nextLine());

                System.out.print("Enter Author: ");
                book.setAuthor(sc.nextLine());

                System.out.print("Enter Category: ");
                book.setCategory(sc.nextLine());

                System.out.print("Enter Quantity: ");
                book.setQuantity(sc.nextInt());

                bookDAO.addBook(book);
                break;

            case 2:

                bookDAO.viewBooks();
                break;

            case 3:

                Book updateBook = new Book();

                System.out.print("Enter Book ID: ");
                updateBook.setBookId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter New Title: ");
                updateBook.setTitle(sc.nextLine());

                System.out.print("Enter New Author: ");
                updateBook.setAuthor(sc.nextLine());

                System.out.print("Enter New Category: ");
                updateBook.setCategory(sc.nextLine());

                System.out.print("Enter New Quantity: ");
                updateBook.setQuantity(sc.nextInt());

                bookDAO.updateBook(updateBook);
                break;

            case 4:

                System.out.print("Enter Book ID: ");
                int bookId = sc.nextInt();

                bookDAO.deleteBook(bookId);
                break;

            case 5:

                User user = new User();

                sc.nextLine();

                System.out.print("Enter Name: ");
                user.setName(sc.nextLine());

                System.out.print("Enter Email: ");
                user.setEmail(sc.nextLine());

                System.out.print("Enter Phone: ");
                user.setPhone(sc.nextLine());

                userDAO.addUser(user);
                break;

            case 6:

                userDAO.viewUsers();
                break;

            case 7:

                System.out.print("Enter Book ID: ");
                int borrowBookId = sc.nextInt();

                System.out.print("Enter User ID: ");
                int borrowUserId = sc.nextInt();

                transactionDAO.borrowBook(borrowBookId, borrowUserId);
                break;

            case 8:

                System.out.print("Enter Transaction ID: ");
                int transactionId = sc.nextInt();

                transactionDAO.returnBook(transactionId);
                break;

            case 9:

                System.out.println("Thank You!");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice!");
            }
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author K.pallavi
 */
import Model.Book;
import java.util.List;

public class BookView {
    public void showBook(Book book) {
        System.out.println(book.toString());
    }

    public void showAllBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book b : books) {
                showBook(b);
            }
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}

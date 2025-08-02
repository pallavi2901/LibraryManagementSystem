/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author K.pallavi
 */
import Model.Book;
import View.BookView;

import java.util.ArrayList;
import java.util.List;

public class BookController {
    private List<Book> books;
    private BookView view;

    public BookController(BookView view) {
        this.view = view;
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        view.showMessage("Book added successfully!");
    }

    public void showAllBooks() {
        view.showAllBooks(books);
    }

    public void searchBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                view.showBook(b);
                return;
            }
        }
        view.showMessage("Book not found.");
    }
}

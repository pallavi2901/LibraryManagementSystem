/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author K.pallavi
 */
import Controller.BookController;
import Model.Book;
import View.BookView;

import java.util.Scanner;

public class LibraryMain {
    public static void main(String[] args) {
        BookView view = new BookView();
        BookController controller = new BookController(view);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\nLibrary Menu:");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // flush newline
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    controller.addBook(new Book(id, title, author));
                    break;
                case 2:
                    controller.showAllBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int bookId = scanner.nextInt();
                    controller.searchBook(bookId);
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}

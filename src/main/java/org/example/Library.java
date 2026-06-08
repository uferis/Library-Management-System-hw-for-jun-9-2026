package org.example;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> listOfBooks = new ArrayList<Book>();
    private String nameOfLibrary;

    public Library(String name){
        this.nameOfLibrary = name;

    }

    public void addBook(Book book){
        listOfBooks.add(book);
        System.out.println("Successfully added");
        System.out.println();
    }

    public void addBook(String author, String title, int year, boolean isAvailable){
        listOfBooks.add(new Book(title, author, year, isAvailable));
        System.out.println("Successfully added");
        System.out.println();
    }

    public void removeBookByTitle(String title){
        for (int i = 0; i < listOfBooks.size(); i++) {
            if(listOfBooks.get(i).getTitle().equals(title)) {
                listOfBooks.remove(i);
            }
        }
        System.out.println("Successfully removed");
        System.out.println();
    }

    public void searchForBookByAuthor(String author) {
        System.out.println("Books found:");

        for (int i = 0; i < listOfBooks.size(); i++) {
            Book book = listOfBooks.get(i);
            if (book.getAuthor().equals(author)) {
                System.out.println(book);

            }
        }
        System.out.println();
    }

    public Book borrowBook(Book book){
        for (int i = 0; i < listOfBooks.size(); i++) {
            if (listOfBooks.get(i).equals(book) && listOfBooks.get(i).isAvailable()) {
                listOfBooks.remove(i);
                System.out.println("Successfully borrowed the book.");
                System.out.println();
                return book;
            }
        }
        System.out.println("We couldn't find the book you're looking for. That will be 20 Euros :).");
        System.out.println();
        return null;
    }

    public void returnBook(Book book){
        listOfBooks.add(book);
    }

    public void displayAllBooks(){
        System.out.println("List of books:");
        for (int i = 0; i < listOfBooks.size(); i++) {
            System.out.println(listOfBooks.get(i));
            System.out.println();
        }
    }


}

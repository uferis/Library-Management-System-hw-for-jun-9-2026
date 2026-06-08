package org.example;

public class Main{
    public static void main(String[] args) {
        Library benedictsLibrary = new Library("St. Benedict's Library");

        Book book1 = new Book("Adventures with Emka", "Emilis Dumbliauskas", 2026, true);
        Book book2 = new Book("Jonas's life obstacles", "Jonas Mikelionis", 2027, false);
        Book book3 = new Book("Eva and Emma", "Eva Janciauskaite", 2023, true);
        Book book4 = new Book("Life of a Diva", "R. S. 'Diva'", 2020, true);
        Book book5 = new Book("Disasters with Emka", "Emilis Dumbliauskas", 2027, false);

        benedictsLibrary.addBook(book1);
        benedictsLibrary.addBook(book2);
        benedictsLibrary.addBook(book3);
        benedictsLibrary.addBook(book4);
        benedictsLibrary.addBook(book5);

        benedictsLibrary.addBook("J. D. Scriptermeister", "A glass of water", 2010, false);

        benedictsLibrary.removeBookByTitle("A glass of water");

        benedictsLibrary.searchForBookByAuthor("Eva Janciauskaite");
        benedictsLibrary.searchForBookByAuthor("Emilis Dumbliauskas");

        Book borrowed1 = benedictsLibrary.borrowBook(book2);
        Book borrowed2 = benedictsLibrary.borrowBook(book4);

        benedictsLibrary.returnBook(book4);

        benedictsLibrary.displayAllBooks();

    }
}
package main.java.review1;

import java.util.*;

class InvalidBookFormatException extends Exception {
    public InvalidBookFormatException(String message) {
        super(message);
    }
}

class BookBuddy {
    private ArrayList<String> books = new ArrayList<>();
    private final int MAX_BOOKS = 100;

    public void addBook(String title, String author) throws InvalidBookFormatException{

        if (title.trim().isEmpty() || author.trim().isEmpty()) {
            throw new InvalidBookFormatException("Invalid input");
        }

        String book = title.trim() + " - " + author.trim();
        books.add(book);
    }

    public void sortBooksAlphabetically(){

        if (books.isEmpty()) {
            System.out.println("No books to sort");
            return;
        }

        Collections.sort(books, new Comparator<String>() {
            public int compare(String b1, String b2){
                String title1 = b1.split(" - ")[0];
                String title2 = b2.split(" - ")[0];
                return title1.compareToIgnoreCase(title2);
            }
        });
        System.out.println("\nSorted Books: ");
        for(String book : books){
            System.out.println(book);
        }
    }
    public void searchByAuthor(String author){
        if(books.isEmpty()){
            System.out.println("Book list is empty");
            return;
        }
        boolean found = false;
        System.out.println("\nSearch Result: ");

        for(String book : books){
            String[] parts = book.split(" - ");

            if(parts.length != 2){
                continue;
            }

            String bookAuthor = parts[1];

            if(bookAuthor.equalsIgnoreCase(author.trim())){
                System.out.println(book);
                found = true;
            }
        }

        if(!found){
            System.out.println("No books found for author: " + author);
        }
    }

    public String[] getBooksArray(){
        return books.toArray(new String[0]);
    }
}

public class DigitalBookShelfApp {

    public static void main(String[] args) {

        BookBuddy app = new BookBuddy();

        try {
            app.addBook("Atomic Habits", "James Clear");
            app.addBook("Alchemist", "Paulo Coelho");
            app.addBook("Deep Work", "Cal Newport");

            System.out.println("Books Added Successfully");

            app.sortBooksAlphabetically();
            app.searchByAuthor("Paulo Coelho");

        } catch (InvalidBookFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

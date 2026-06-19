package com.mycompany.librarymanagmentsystem;

public class LibraryDemo {
    public static void main(String[] args) {
        // Create library
        Library library = new Library();

        // Create books
        Book book1 = new Book("978-0-13-235088-4", "Clean Code", "Robert C. Martin");
        Book book2 = new Book("978-0-201-63361-0", "Design Patterns", "Erich Gamma");
        Book book3 = new Book("978-0-596-52068-7", "Head First Java", "Kathy Sierra");

        // Add books to library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Create members
        Member member1 = new Member("M001", "Alice Johnson");
        Member member2 = new Member("M002", "Bob Smith");

        // Register members
        library.registerMember(member1);
        library.registerMember(member2);

        // Print initial state
        System.out.println("=== INITIAL LIBRARY STATE ===\n");
        System.out.println(library);

        // Lend a book to a member
        System.out.println("=== LENDING BOOKS ===\n");
        library.lendBook("M001", "Clean Code");
        library.lendBook("M002", "Design Patterns");
        
        // Attempt to lend a book that's already on loan (should be rejected)
        System.out.println("\n--- Attempting invalid operation ---");
        library.lendBook("M001", "Clean Code"); // Should fail - already on loan

        // Print state after lending
        System.out.println("\n=== LIBRARY STATE AFTER LENDING ===\n");
        System.out.println(library);

        // Return a book
        System.out.println("=== RETURNING BOOKS ===\n");
        library.returnBook("Clean Code");
        
        // Attempt to return a book not on loan (should be rejected)
        System.out.println("\n--- Attempting invalid operation ---");
        library.returnBook("Clean Code"); // Should fail - already returned

        // Print final state
        System.out.println("\n=== FINAL LIBRARY STATE ===\n");
        System.out.println(library);
    }
}
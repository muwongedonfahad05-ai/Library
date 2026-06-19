package com.mycompany.librarymanagmentsystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public Book searchByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    /**
     * Lends a book to a member.
     * Enforces the "at most one active loan per book" rule.
     * 
     * @param memberId The ID of the member borrowing the book
     * @param bookTitle The title of the book to borrow
     * @return true if lending was successful, false otherwise
     */
    public boolean lendBook(String memberId, String bookTitle) {
        // Find the member
        Member member = null;
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) {
                member = m;
                break;
            }
        }
        if (member == null) {
            System.out.println("ERROR: Member not found.");
            return false;
        }

        // Find the book
        Book book = searchByTitle(bookTitle);
        if (book == null) {
            System.out.println("ERROR: Book not found.");
            return false;
        }

        // Check if book is available (enforces "at most one active loan per book")
        if (!book.isAvailable()) {
            System.out.println("ERROR: Book '" + bookTitle + 
                             "' is currently on loan and cannot be lent.");
            return false;
        }

        // Create loan
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(14); // 2-week loan period
        Loan loan = new Loan(member, book, borrowDate, dueDate);

        // Update book status
        book.setAvailable(false);
        
        // Add loan to member's list
        member.addLoan(loan);

        System.out.println("SUCCESS: Book '" + bookTitle + "' lent to " + 
                         member.getName());
        return true;
    }

    /**
     * Returns a book to the library.
     * 
     * @param bookTitle The title of the book to return
     * @return true if return was successful, false otherwise
     */
    public boolean returnBook(String bookTitle) {
        Book book = searchByTitle(bookTitle);
        if (book == null) {
            System.out.println("ERROR: Book not found.");
            return false;
        }

        // Find the loan for this book
        Loan loanToRemove = null;
        Member loanMember = null;

        for (Member member : members) {
            for (Loan loan : member.getLoans()) {
                if (loan.getBook().equals(book)) {
                    loanToRemove = loan;
                    loanMember = member;
                    break;
                }
            }
            if (loanToRemove != null) break;
        }

        if (loanToRemove == null) {
            System.out.println("ERROR: Book '" + bookTitle + 
                             "' is not currently on loan.");
            return false;
        }

        // Remove loan and update book status
        loanMember.removeLoan(loanToRemove);
        book.setAvailable(true);

        System.out.println("SUCCESS: Book '" + bookTitle + "' returned by " + 
                         loanMember.getName());
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("========== LIBRARY STATUS ==========\n");
        sb.append("Books in Library:\n");
        for (Book book : books) {
            sb.append("  - ").append(book).append("\n");
        }
        sb.append("\nMembers Registered:\n");
        for (Member member : members) {
            sb.append("  - ").append(member).append("\n");
            for (Loan loan : member.getLoans()) {
                sb.append("      ").append(loan).append("\n");
            }
        }
        return sb.toString();
    }
}
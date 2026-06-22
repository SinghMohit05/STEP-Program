class Book {
    // Private variables
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    // Static variables
    private static int totalBooks = 0;
    private static int availableBooks = 0;

    // Constructor
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // by default every new book is available
        totalBooks++;
        availableBooks++;
    }

    // Issue a book
    public boolean issueBook() {
        if (isAvailable) {
            isAvailable = false;
            availableBooks--;
            return true;
        } else {
            System.out.println("Book " + bookId + " is already issued.");
            return false;
        }
    }

    // Return a book
    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            availableBooks++;
        }
    }

    // Display book information
    public void displayBookInfo() {
        System.out.println("----- Book Info -----");
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("----------------------");
    }

    // Getters
    public String getBookId() {
        return bookId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Static getters
    public static int getTotalBooks() {
        return totalBooks;
    }

    public static int getAvailableBooks() {
        return availableBooks;
    }
}

// ----------------------------

class Member {
    private String memberId;
    private String memberName;
    private String[] booksIssued;
    private int bookCount;

    // Constructor
    public Member(String memberId, String memberName, int maxBooks) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.booksIssued = new String[maxBooks]; // array to hold issued book IDs
        this.bookCount = 0;
    }

    // Borrow book
    public void borrowBook(Book book) {
        if (bookCount == booksIssued.length) {
            System.out.println(memberName + " cannot borrow more books (limit reached).");
            return;
        }

        if (book.issueBook()) {
            booksIssued[bookCount] = book.getBookId();
            bookCount++;
            System.out.println(memberName + " borrowed book: " + book.getBookId());
        } else {
            System.out.println("Book " + book.getBookId() + " is not available.");
        }
    }

    // Return book
    public void returnBook(String bookId, Book[] books) {
        boolean found = false;

        for (int i = 0; i < bookCount; i++) {
            if (booksIssued[i].equals(bookId)) {
                // Shift array elements after returning
                for (int j = i; j < bookCount - 1; j++) {
                    booksIssued[j] = booksIssued[j + 1];
                }
                booksIssued[bookCount - 1] = null;
                bookCount--;

                // Update book availability
                for (Book b : books) {
                    if (b.getBookId().equals(bookId)) {
                        b.returnBook();
                        break;
                    }
                }

                System.out.println(memberName + " returned book: " + bookId);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(memberName + " has not borrowed book: " + bookId);
        }
    }

    // Display member info
    public void displayMemberInfo() {
        System.out.println("===== Member Info =====");
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + memberName);
        System.out.print("Books Issued: ");
        if (bookCount == 0) {
            System.out.println("None");
        } else {
            for (int i = 0; i < bookCount; i++) {
                System.out.print(booksIssued[i] + " ");
            }
            System.out.println();
        }
        System.out.println("========================");
    }
}

// ----------------------------

public class LibrarySystemDemo {
    public static void main(String[] args) {
        // Create some books
        Book[] books = new Book[3];
        books[0] = new Book("B001", "Java Programming", "James Gosling");
        books[1] = new Book("B002", "C++ Basics", "Bjarne Stroustrup");
        books[2] = new Book("B003", "Python Guide", "Guido van Rossum");

        // Create members
        Member m1 = new Member("M001", "Alice", 2);
        Member m2 = new Member("M002", "Bob", 2);

        // Borrow books
        m1.borrowBook(books[0]); // Alice borrows Java
        m1.borrowBook(books[1]); // Alice borrows C++
        m1.borrowBook(books[2]); // Alice cannot borrow (limit reached)

        m2.borrowBook(books[1]); // Bob tries to borrow C++ (not available)

        // Display info
        m1.displayMemberInfo();
        m2.displayMemberInfo();

        // Return book
        m1.returnBook("B001", books); // Alice returns Java
        m2.borrowBook(books[0]);      // Bob borrows Java now

        // Show final states
        System.out.println("\n--- Final Book Status ---");
        for (Book b : books) {
            b.displayBookInfo();
        }

        System.out.println("Total Books: " + Book.getTotalBooks());
        System.out.println("Available Books: " + Book.getAvailableBooks());
    }
}

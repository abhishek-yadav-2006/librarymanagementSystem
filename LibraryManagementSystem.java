import java.util.ArrayList;
import java.util.Scanner;

abstract class User {
    protected String name;
    protected String id;

    public User(String name, String id) {
        this.name = name;
        this.id = id;
    }

    abstract void borrowBook(Book book, Library library);
    abstract void returnBook(Book book, Library library);
}

class Member extends User {
    public Member(String name, String id) {
        super(name, id);
    }

    @Override
    void borrowBook(Book book, Library library) {
        if(library.lendBook(book)) {
            System.out.println(name + " borrowed \"" + book.getTitle() + "\"");
        } else {
            System.out.println("\"" + book.getTitle() + "\" is not available right now.");
        }
    }

    @Override
    void returnBook(Book book, Library library) {
        library.receiveBook(book);
        System.out.println(name + " returned \"" + book.getTitle() + "\"");
    }
}

class Book {
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public String getAuthor() {
        return author;
    }
}

class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("\"" + book.getTitle() + "\" added to library!");
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println(member.name + " registered with ID: " + member.id);
    }

    public Member findMemberById(String id) {
        for(Member member : members) {
            if(member.id.equalsIgnoreCase(id)) return member;
        }
        return null;
    }

    public void viewBooks() {
        System.out.println("\nBooks in Library:");
        for(Book book : books) {
            System.out.println(book.getTitle() + " by " + book.getAuthor() + 
                               " | Available: " + book.isAvailable());
        }
    }

    public boolean lendBook(Book book) {
        if(book.isAvailable()) {
            book.setAvailable(false);
            return true;
        }
        return false;
    }

    public void receiveBook(Book book) {
        book.setAvailable(true);
    }

    public ArrayList<Book> getBooks() {
        return books;
    }
}

class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("Java Basics", "James Gosling"));
        library.addBook(new Book("Python Guide", "Guido van Rossum"));
        library.addBook(new Book("C++ Fundamentals", "Bjarne Stroustrup"));

        library.addMember(new Member("Abhishek", "bcs2023244"));
        library.addMember(new Member("Rohit", "bcs2023245"));
        library.addMember(new Member("Sneha", "bcs2023246"));

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    library.viewBooks();
                    break;
                case 2:
                    System.out.print("Enter your Student ID: ");
                    String borrowId = sc.nextLine();
                    Member borrowMember = library.findMemberById(borrowId);
                    if(borrowMember == null) {
                        System.out.println("Member not found!");
                        break;
                    }
                    System.out.print("Enter book title to borrow: ");
                    String borrowTitle = sc.nextLine();
                    boolean foundBorrow = false;
                    for(Book book : library.getBooks()) {
                        if(book.getTitle().equalsIgnoreCase(borrowTitle)) {
                            borrowMember.borrowBook(book, library);
                            foundBorrow = true;
                            break;
                        }
                    }
                    if(!foundBorrow) System.out.println("Book not found!");
                    break;
                case 3:
                    System.out.print("Enter your Student ID: ");
                    String returnId = sc.nextLine();
                    Member returnMember = library.findMemberById(returnId);
                    if(returnMember == null) {
                        System.out.println("Member not found!");
                        break;
                    }
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    boolean foundReturn = false;
                    for(Book book : library.getBooks()) {
                        if(book.getTitle().equalsIgnoreCase(returnTitle)) {
                            returnMember.returnBook(book, library);
                            foundReturn = true;
                            break;
                        }
                    }
                    if(!foundReturn) System.out.println("Book not found!");
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 0);

        sc.close();
    }
}

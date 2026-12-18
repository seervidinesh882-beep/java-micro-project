package java_micro_project;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LibraryManagementSystem {

    static Scanner sc = new Scanner(System.in);

    // Book details
    static String[] bookId = new String[100];
    static String[] bookName = new String[100];
    static String[] author = new String[100];
    static int[] copies = new int[100];
    static int bookCount = 0;

    // Student details
    static String[] studentId = new String[100];
    static String[] studentName = new String[100];
    static int studentCount = 0;

    // Loan details
    static String[] loanId = new String[100];
    static String[] issuedBook = new String[100];
    static String[] issuedStudent = new String[100];
    static LocalDate[] dueDate = new LocalDate[100];
    static LocalDate[] returnDate = new LocalDate[100];
    static int loanCount = 0;

    static final int FINE_PER_DAY = 5;
    static final int LOAN_DAYS = 14;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== COLLEGE LIBRARY SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register Student");
            System.out.println("3. Display Books");
            System.out.println("4. Search Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Display Active Loans");
            System.out.println("8. Display Overdue Loans");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addBook();
                    break;

                case 2:
                    registerStudent();
                    break;

                case 3:
                    displayBooks();
                    break;

                case 4:
                    searchBook();
                    break;

                case 5:
                    issueBook();
                    break;

                case 6:
                    returnBook();
                    break;

                case 7:
                    displayLoans();
                    break;

                case 8:
                    displayOverdue();
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // Add a book
    static void addBook() {

        System.out.print("Enter Book ID: ");
        String id = sc.nextLine();

        if (findBook(id) != -1) {
            System.out.println("Book already exists!");
            return;
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author: ");
        String a = sc.nextLine();

        System.out.print("Enter Copies: ");
        int c = Integer.parseInt(sc.nextLine());

        if (id.isBlank() || name.isBlank()
                || a.isBlank() || c <= 0) {
            System.out.println("Invalid details!");
            return;
        }

        bookId[bookCount] = id;
        bookName[bookCount] = name;
        author[bookCount] = a;
        copies[bookCount] = c;

        bookCount++;

        System.out.println("Book added successfully!");
    }

    // Register a student
    static void registerStudent() {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        if (findStudent(id) != -1) {
            System.out.println("Student already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (id.isBlank() || name.isBlank()) {
            System.out.println("Invalid details!");
            return;
        }

        studentId[studentCount] = id;
        studentName[studentCount] = name;

        studentCount++;

        System.out.println("Student registered successfully!");
    }

    // Display all books
    static void displayBooks() {

        if (bookCount == 0) {
            System.out.println("No books available.");
            return;
        }

        for (int i = 0; i < bookCount; i++) {

            System.out.println(
                bookId[i] + " | " +
                bookName[i] + " | " +
                author[i] + " | Copies: " +
                copies[i]
            );
        }
    }

    // Search book
    static void searchBook() {

        System.out.print("Enter Book Name: ");
        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < bookCount; i++) {

            if (bookName[i].toLowerCase()
                    .contains(search.toLowerCase())) {

                System.out.println(
                    bookId[i] + " | " +
                    bookName[i] + " | " +
                    author[i]
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // Issue book
    static void issueBook() {

        System.out.print("Enter Loan ID: ");
        String lid = sc.nextLine();

        if (findLoan(lid) != -1) {
            System.out.println("Loan ID already exists!");
            return;
        }

        System.out.print("Enter Book ID: ");
        String bid = sc.nextLine();

        int b = findBook(bid);

        if (b == -1 || copies[b] <= 0) {
            System.out.println("Book unavailable!");
            return;
        }

        System.out.print("Enter Student ID: ");
        String sid = sc.nextLine();

        if (findStudent(sid) == -1) {
            System.out.println("Student not registered!");
            return;
        }

        loanId[loanCount] = lid;
        issuedBook[loanCount] = bid;
        issuedStudent[loanCount] = sid;

        dueDate[loanCount] =
            LocalDate.now().plusDays(LOAN_DAYS);

        returnDate[loanCount] = null;

        copies[b]--;
        loanCount++;

        System.out.println("Book issued successfully!");
        System.out.println("Due Date: " +
            dueDate[loanCount - 1]);
    }

    // Return book and calculate fine
    static void returnBook() {

        System.out.print("Enter Loan ID: ");
        String lid = sc.nextLine();

        int l = findLoan(lid);

        if (l == -1) {
            System.out.println("Loan not found!");
            return;
        }

        if (returnDate[l] != null) {
            System.out.println("Book already returned!");
            return;
        }

        LocalDate today = LocalDate.now();
        returnDate[l] = today;

        int b = findBook(issuedBook[l]);

        if (b != -1) {
            copies[b]++;
        }

        long lateDays =
            ChronoUnit.DAYS.between(dueDate[l], today);

        if (lateDays < 0) {
            lateDays = 0;
        }

        long fine = lateDays * FINE_PER_DAY;

        System.out.println("Book returned successfully!");
        System.out.println("Late Days: " + lateDays);
        System.out.println("Fine: Rs. " + fine);
    }

    // Display active loans
    static void displayLoans() {

        boolean found = false;

        for (int i = 0; i < loanCount; i++) {

            if (returnDate[i] == null) {

                System.out.println(
                    "Loan: " + loanId[i] +
                    " | Book: " + issuedBook[i] +
                    " | Student: " + issuedStudent[i] +
                    " | Due: " + dueDate[i]
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No active loans.");
        }
    }

    // Display overdue loans
    static void displayOverdue() {

        LocalDate today = LocalDate.now();
        boolean found = false;

        for (int i = 0; i < loanCount; i++) {

            if (returnDate[i] == null &&
                    today.isAfter(dueDate[i])) {

                System.out.println(
                    "Loan ID: " + loanId[i] +
                    " | Late Days: " +
                    ChronoUnit.DAYS.between(
                        dueDate[i], today
                    )
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No overdue books.");
        }
    }

    // Find book using ID
    static int findBook(String id) {

        for (int i = 0; i < bookCount; i++) {

            if (bookId[i].equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }

    // Find student using ID
    static int findStudent(String id) {

        for (int i = 0; i < studentCount; i++) {

            if (studentId[i].equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }

    // Find loan using ID
    static int findLoan(String id) {

        for (int i = 0; i < loanCount; i++) {

            if (loanId[i].equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }
}

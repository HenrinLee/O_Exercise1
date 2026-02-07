package O_Exercise1;

import java.util.Date;
import java.util.Scanner;

public class TextBook extends Book {

    private String status;

    public TextBook(String bookId, String publisher, Date entryDate, double unitPrice,
            double quantity, String status) {
        super(bookId, publisher, entryDate, unitPrice, quantity);
        this.status = status;
    }

    public TextBook() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addBook() {
        Scanner sc = new Scanner(System.in);
        super.addBook();
        System.out.println("enter Status: ");
        setStatus(sc.nextLine());
        System.out.println("textbook added successfully.");

    }

    public void updateBook(String id) {
        if (getBookID().equals(id)) {
            Scanner scanner = new Scanner(System.in);
            super.updateBook(id);
            System.out.print("Enter new Status: ");
            setStatus(scanner.nextLine());
            System.out.println("TextBook updated successfully.");
        } else {
            System.out.println("TextBook with ID " + id + " not found.");
        }
    }

    public void displayBook() {
        super.displayBook();
        System.out.println("Status: " + getStatus());
    }
}

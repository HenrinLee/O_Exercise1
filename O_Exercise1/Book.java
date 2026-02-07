package O_Exercise1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;

public abstract class Book implements IBook {

    private String bookID;
    private String publisher;
    private Date entryDate;
    private double quantity;
    private double unitPrice;

    public Book() {

    }

    public Book(String bookID, String publisher, Date entryDate, double quantity, double unitPrice) {
        this.bookID = bookID;
        this.publisher = publisher;
        this.entryDate = entryDate;
        this.quantity = quantity;
        this.unitPrice = unitPrice;

    }

    public String getBookID() {
        return bookID;
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void addBook() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter book id: ");
            setBookID(scanner.nextLine());
            System.out.print("Enter publisher: ");
            setPublisher(scanner.nextLine());
            System.out.print("Enter price: ");
            setUnitPrice(scanner.nextDouble());
            System.out.print("Enter quantity: ");
            setQuantity(scanner.nextDouble());
            scanner.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            System.out.print("Enter entryDate: ");
            String entryDateString = scanner.nextLine();
            setEntryDate(sdf.parse(entryDateString));
        } catch (ParseException e) {
            System.out.println(e);

        }

    }

    public void updateBook(String id) {
        if (this.bookID.equals(id)) {
            try {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Enter publisher: ");
                setPublisher(scanner.nextLine());
                System.out.print("Enter price: ");
                setUnitPrice(scanner.nextDouble());
                System.out.print("Enter quantity: ");
                setQuantity(scanner.nextDouble());
                scanner.nextLine();
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                System.out.print("Enter entryDate: ");
                String entryDateString = scanner.nextLine();
                setEntryDate(sdf.parse(entryDateString));
            } catch (ParseException e) {
                System.out.println(e);
            }
        }
    }

    public void displayBook() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("ID: " + getBookID() + ", publisher: " + getPublisher() + ","
                + "entryDate: " + sdf.format(entryDate) 
                + ", unitPrice: " + getUnitPrice() + ", quantity: " + getQuantity());
    } 
}


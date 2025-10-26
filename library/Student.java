package library;
import java.time.*;
import java.util.*;

public class Student extends User 
{
    List<BorrowRecord> borrowed = new ArrayList<>();

    public Student(String name, int id) 
    {
        super(name, id);
    }

    @Override
    public void menu(Scanner scanner, Library library) {
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Borrowed Books");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            switch (choice) 
            {
                case 1:
                    library.displayBooks();
                    break;
                case 2:
                    try 
                    {
                        System.out.print("Enter Book ID to borrow: ");
                        int bookId = scanner.nextInt();
                        Books book = library.getBook(bookId);
                        if (!book.isAvailable || book.copies <= 0) 
                        {
                            throw new BookNotAvailableException("Book not available for borrowing.");
                        }
                        borrowed.add(new BorrowRecord(bookId));
                        book.borrow();
                        System.out.println("Borrowed: " + book.title);
                    } 
                    catch (BookNotAvailableException e) 
                    {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    boolean found = false;
                    for (BorrowRecord record : borrowed) 
                    {
                        if (record.bookId == returnId && record.returnDate == null) 
                        {
                            try 
                            {
                                Books book = library.getBook(returnId);
                                book.returnbook();
                                record.returnDate = LocalDate.now();
                                int fee = record.getLateFee(10, 14); // ₹10 per day after 14 days
                                if (fee > 0) 
                                {
                                    System.out.println("Late fee: ₹" + fee);
                                } 
                                else 
                                {
                                    System.out.println("Returned on time.");
                                }
                                System.out.println("Returned: " + book.title);
                                found = true;
                                break;
                            } 
                            catch (BookNotAvailableException e) 
                            {
                                System.out.println("Error: " + e.getMessage());
                            }
                        }
                    }
                    if (!found) 
                    {
                        System.out.println("You haven't borrowed this book or already returned it.");
                    }
                    break;
                case 4:
                    System.out.println("--- Borrowed Books ---");
                    for (BorrowRecord record : borrowed) 
                    {
                        String status = (record.returnDate == null) ? "Not returned" : "Returned on " + record.returnDate;
                        System.out.println("Book ID: " + record.bookId + ", Issued: " + record.issueDate + ", Status: " + status);
                    }
                    break;
                case 5:
                    System.out.println("Exiting..");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

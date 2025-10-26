package library;
import java.time.LocalDate;

public class BorrowRecord 
{
    public int bookId;
    public LocalDate issueDate;
    public LocalDate returnDate;

    public BorrowRecord(int bookId) 
    {
        this.bookId = bookId;
        this.issueDate = LocalDate.now();
        this.returnDate = null;
    }

    public long getLateDays(int allowedDays) 
    {
        LocalDate due = issueDate.plusDays(allowedDays);
        if (returnDate == null) return 0;
        return Math.max(0, returnDate.toEpochDay() - due.toEpochDay());
    }

    public int getLateFee(int perDayFee, int allowedDays) 
    {
        return (int)(getLateDays(allowedDays) * perDayFee);
    }
}

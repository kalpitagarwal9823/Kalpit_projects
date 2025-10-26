package library;

public class Books
{
    String title;
    String author;
    int bookId;
    boolean  isAvailable;
    int copies;

    public Books( int bookId, String title, String author, int copies)
    {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.copies = copies;
        this.isAvailable = copies > 0;
    }

    public void borrow() throws BookNotAvailableException
    {
        if(copies<=0) throw new BookNotAvailableException("Book not Available");
        copies--;
        isAvailable = copies > 0;
    }

    public void returnbook()
    {
        copies++;
        isAvailable = true;
    }

    @Override public String toString()
    {
        return bookId + ": " + title + " by " + author + " copies: " + copies;
    }
}
package library;
public class DuplicateBookIdException extends Exception 
{
    public DuplicateBookIdException(String message) 
    {
        super(message);
    }
}

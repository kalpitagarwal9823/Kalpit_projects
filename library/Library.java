package library;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Library 
{
    List<Books> books = new ArrayList<>();
    List<User> users = new ArrayList<>();

    private static final String BOOKS_FILE = "books.txt";
    private static final String USERS_FILE = "users.txt";
    private static final String BORROWED_BOOKS_FILE = "borrowed_books.txt";

    public void addBook(Books book) throws DuplicateBookIdException 
    {
        for (Books b : books) 
        {
            if (b.bookId == book.bookId) 
            {
                throw new DuplicateBookIdException("Book ID already exists: " + book.bookId);
            }
        }
        books.add(book);
    }

    public void removeBook(int bookId) throws BookNotAvailableException 
    {
        boolean removed = books.removeIf(book -> book.bookId == bookId);
        if (!removed) throw new BookNotAvailableException("Book not found.");
    }

    public Books getBook(int bookId) throws BookNotAvailableException 
    {
        for (Books book : books) 
        {
            if (book.bookId == bookId) return book;
        }
        throw new BookNotAvailableException("Book not found.");
    }

    public void displayBooks() 
    {
        System.out.println("\n--- Available Books ---");
        for (Books book : books) 
        {
            System.out.println(book);
        }
    }

    public void registerUser(User user) throws DuplicateUserIdException 
    {
        for (User u : users) 
        {
            if (u.userid == user.userid) throw new DuplicateUserIdException("User ID already exists: " + user.userid);
        }
        users.add(user);
    }

    public User getUser(int id) throws InvalidUserException 
    {
        for (User u : users) 
        {
            if (u.userid == id) return u;
        }
        throw new InvalidUserException("User not found.");
    }

    //loads data from files
    public Library() 
    {
        loadBooksFromFile();
        loadUsersFromFile();
        loadBorrowedBooksFromFile();
    }

    //save all data to files
    public void saveAllToFile() 
    {
        saveBooksToFile();
        saveUsersToFile();
        saveBorrowedBooksToFile();
    }

    public void loadBooksFromFile() 
    {
        try (BufferedReader br = new BufferedReader(new FileReader(BOOKS_FILE))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                int copies = Integer.parseInt(parts[3]);
                books.add(new Books(id, title, author, copies));
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Books file not found. Starting with empty book list.");
        }
    }

    public void saveBooksToFile() 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKS_FILE))) 
        {
            for (Books book : books) 
            {
                bw.write(book.bookId + "," + book.title + "," + book.author + "," + book.copies);
                bw.newLine();
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error saving books.");
        }
    }

    public void loadUsersFromFile() 
    {
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String type = parts[2];
                if (type.equalsIgnoreCase("student")) 
                {
                    users.add(new Student(name, id));
                } else if (type.equalsIgnoreCase("librarian")) 
                {
                    users.add(new Librarian(name, id));
                }
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Users file not found. Starting with empty user list.");
        }
    }

    public void saveUsersToFile() 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE))) 
        {
            for (User u : users) 
            {
                String type = (u instanceof Student) ? "student" : "librarian";
                bw.write(u.userid + "," + u.name + "," + type);
                bw.newLine();
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error saving users.");
        }
    }

    // Save borrowed books to file
    private void saveBorrowedBooksToFile() 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BORROWED_BOOKS_FILE))) 
        {
            for (User u : users) 
            {
                if (u instanceof Student) 
                {
                    Student student = (Student) u;
                    for (BorrowRecord record : student.borrowed) 
                    {
                        // Write "null" if returnDate is null, else write the actual returnDate
                        bw.write(student.userid + "," + record.bookId + "," + record.issueDate + "," + (record.returnDate == null ? "null" : record.returnDate) + "\n");
                    }
                }
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error saving borrowed books.");
        }
    }

    // Load borrowed books from file
    private void loadBorrowedBooksFromFile() 
    {
        try (BufferedReader br = new BufferedReader(new FileReader(BORROWED_BOOKS_FILE))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] parts = line.split(",");
            
                // Ensures the line has exactly 4 parts
                if (parts.length != 4) 
                {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }
            
                try 
                {
                    int userId = Integer.parseInt(parts[0]);
                    int bookId = Integer.parseInt(parts[1]);
                    LocalDate issueDate = LocalDate.parse(parts[2]);
                
                    // Check if the returnDate is "null" and treat it as null
                    LocalDate returnDate = "null".equals(parts[3]) ? null : LocalDate.parse(parts[3]);

                    User user = getUser(userId);
                    if (user instanceof Student) 
                    {
                        BorrowRecord record = new BorrowRecord(bookId);
                        record.issueDate = issueDate;
                        record.returnDate = returnDate;
                        ((Student) user).borrowed.add(record); // Add the borrowed record to the student's list
                    }
                } 
                catch (NumberFormatException | DateTimeParseException e) 
                {
                    System.out.println("Error processing line: " + line + " (" + e.getMessage() + ")");
                } 
                catch (InvalidUserException e) 
                {
                    System.out.println("User not found for ID: " + parts[0]);
                }
            }
        }
        catch (IOException e) 
        {
            System.out.println("No previous borrowed books data found.");
        }
    }

}

package library;

import java.util.Scanner;

public class Librarian extends User
{
    public Librarian(String name, int userid) 
    {
        super(name, userid);
    }

    @Override public void menu(Scanner scanner, Library library)
    {
         while (true) 
        {
            System.out.println("\n--- Librarian Menu ---");
            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Remove Book");
            System.out.println("4. Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) 
            {
                case 1:
                    library.displayBooks();
                    break;
                case 2:
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    System.out.print("Enter Copies: ");
                    int copies = scanner.nextInt();

                    Books book = new Books( id, title, author, copies);
                    try 
                    {
                        library.addBook(book);
                        System.out.println("Book added successfully.");
                    } 
                    catch (DuplicateBookIdException e) 
                    {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = scanner.nextInt();
                    try 
                    {
                        library.removeBook(removeId);
                        System.out.println("Book removed.");
                    } 
                    catch (Exception e) 
                    {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Exiting..");
                    return;
                default:
                    System.out.println("Invalid choice!!");
            }
        }
    }
}
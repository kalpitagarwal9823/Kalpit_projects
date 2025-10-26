import java.util.Scanner;
import library.*;

public class Library_Management 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        while (true) 
        {
            System.out.println("\n--- Welcome to the Library ---");
            System.out.println("1. Login as Student");
            System.out.println("2. Login as Librarian");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int typeChoice = scanner.nextInt();

            switch (typeChoice) 
            {
                case 1:
                case 2:
                    System.out.print("Enter your User ID: ");
                    int userId = scanner.nextInt();

                    try 
                    {
                        User user = library.getUser(userId);

                        switch (typeChoice) 
                        {
                            case 1:
                                if (user instanceof Student) 
                                {
                                    user.menu(scanner, library);
                                } 
                                else 
                                {
                                    System.out.println("Error: User type mismatch! Expected Student.");
                                }
                                break;

                            case 2:
                                if (user instanceof Librarian) 
                                {
                                    user.menu(scanner, library);
                                } else 
                                {
                                    System.out.println("Error: User type mismatch! Expected Librarian.");
                                }
                                break;
                        }
                    } 
                    catch (InvalidUserException e) 
                    {
                        if (typeChoice == 1) 
                        {
                            System.out.println("Student not found.");
                            System.out.print("Do you want to register as a new student? (yes/no): ");
                            String choice = scanner.next();

                            switch (choice.toLowerCase()) 
                            {
                                case "yes":
                                    System.out.print("Enter your name: ");
                                    scanner.nextLine();
                                    String name = scanner.nextLine();

                                    Student newStudent = new Student(name, userId);
                                    try 
                                    {
                                        library.registerUser(newStudent);
                                        System.out.println("Student registered successfully!");
                                        newStudent.menu(scanner, library);
                                    } 
                                    catch (DuplicateUserIdException ex) 
                                    {
                                        System.out.println("Error during registration: " + ex.getMessage());
                                    }
                                    break;

                                case "no":
                                    System.out.println("Registration canceled.");
                                    break;

                                default:
                                    System.out.println("Invalid choice.");
                                    break;
                            }
                        } 
                        else 
                        {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    break;

                case 3:
                    library.saveAllToFile();
                    System.out.println("Exiting library system...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}

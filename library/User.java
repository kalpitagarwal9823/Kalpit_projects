package library;
import java.util.Scanner;

public abstract class User
{
    protected String name;
    protected int userid;

    public User(String name, int userid)
    {
        this.name = name;
        this.userid = userid;
    }

    public abstract void menu(Scanner scanner, Library library);
}
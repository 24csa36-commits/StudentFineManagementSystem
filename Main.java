import java.util.Scanner;
import FileHandling.*; 

class Main
{
    public static void main(String[] args)
    {
    while(true)
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("1.Register\n2.Login\n3.Exit");
    int choice = sc.nextInt();
    switch(choice)
    {
        case 1:
            System.out.println("Enter name:");
            String name = sc.next();
            System.out.println("Enter email:");
            String email = sc.next();
            System.out.println("Enter password:");
            String password = sc.next();
            System.out.println("Enter role:");
            String role = sc.next();
            System.out.println("Enter balance:");
            String balance = sc.next();
            System.out.println("Registration successful! You can now log in.");
            FileHandler.addUser(name, email, password, role, balance);
            break;
        case 2:
            System.out.println("Enter username:");
            String loginUsername = sc.next();
            System.out.println("Enter password:");
            String loginPassword = sc.next();
            FileHandler.authenticateUser(loginUsername, loginPassword);
            break;
        case 3:
            System.out.println("Exiting...");
            System.exit(0);
        default:
            System.out.println("Invalid choice. Please try again.");
    }
}
}
}
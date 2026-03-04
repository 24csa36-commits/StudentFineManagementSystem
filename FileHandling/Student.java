package FileHandling;
import java.util.Scanner;
import java.io.*;
public class Student {
    public static void showStudentMenu()
    {
        System.out.println("1.View Profile\n2.Edit Profile\n3.Logout");
        Scanner sc=new Scanner(System.in);
        int choice= sc.nextInt();
        System.out.println("enter your username:");
        String username=sc.next();
        FileHandler fh=new FileHandler();
        switch(choice)
        {
            case 1:
                
                fh.viewProfile(username);
                break;
            case 2:
                fh.editProfile(username);
                break;
            case 3:
                System.out.println("Logging Out...");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}
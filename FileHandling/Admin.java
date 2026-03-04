package FileHandling;
import java.io.*;
import java.util.Scanner;

public class Admin{
    public static void showAdminMenu()
    {
        Scanner sc=new Scanner(System.in);
        while(true)
        {
            System.out.println("Admin Menu:");
            System.out.println("1. View All Payments");
            System.out.println("2. Filter payments by fine type");
            System.out.println("3. Filter payments by student");
            System.out.println("4. Filter payments by date");
            System.out.println("5. Filter payments by type within date range");
            System.out.println("6. Add payments ");
            System.out.println("7. Update payments ");
            System.out.println("8. Delete payments ");
            System.out.println("9. Logout");
            int choice=sc.nextInt();
            PaymentHandler ph = new PaymentHandler();
            switch(choice)
            {
                case 1:
                    ph.viewAllPayments();
                    break;
                case 2:
                    ph.filterPaymentsByFineType();
                    break;
                case 3:
                    ph.filterPaymentsByStudent();
                    return;
                case 4:
                    ph.filterPaymentsByDate();
                    break;
                case 5:
                    ph.filterPaymentsByTypeWithinDateRange();
                    break;
                case 6:
                    System.out.println("Enter student username:");
                    String username=sc.next();
                    System.out.println("Enter payment amount:");
                    String amount=sc.next();
                    ph.addPayment(username,amount);
                    break;
                case 7:
                    System.out.println("Enter student username:");
                    String updateUsername=sc.next();
                    System.out.println("Enter new balance:");
                    String newBalance=sc.next();
                    ph.updatePayment(updateUsername,newBalance);
                    break;
                case 8:
                    System.out.println("Enter student username to delete payment:");
                    String deleteUsername=sc.next();
                    ph.deletePayment(deleteUsername);
                    break;
                case 9:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
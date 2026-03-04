package FileHandling;
import java.io.*;
import java.util.Scanner;
public class Cashier{
    public static void showCashierMenu()
        {
                Scanner sc=new Scanner(System.in);
                while(true)
                {
                    System.out.println("Cashier Menu:");
                    System.out.println("1. Add Payment");
                    System.out.println("2. Update Payment");
                    System.out.println("3. Delete Payment");
                    System.out.println("4. Logout");
                    int choice=sc.nextInt();
                    PaymentHandler ph = new PaymentHandler();

                    switch(choice)
                    {
                        case 1:
                            System.out.println("Enter student username:");
                            String username=sc.next();
                            System.out.println("Enter payment amount:");
                            String amount=sc.next();
                            ph.addPayment(username,amount);
                            break;
                        case 2:
                            System.out.println("Enter student username:");
                            String updateUsername=sc.next();
                            System.out.println("Enter new balance:");
                            String newBalance=sc.next();
                            ph.updatePayment(updateUsername,newBalance);
                            break;
                        case 3:
                            System.out.println("Enter student username:");
                            String deleteUsername=sc.next();
                            ph.deletePayment(deleteUsername);
                            break;
                        case 4:
                            System.out.println("Logging out...");
                            return;
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                }
            }
        }
package FileHandling;
import java.io.*;
import java.util.Scanner;
public class PaymentHandler {
          public static void viewAllPayments()
          {
            try(FileReader fr=new FileReader("payments.csv");
                BufferedReader br=new BufferedReader(fr))
                {
                    String line;
                    while((line=br.readLine())!=null)
                    {
                        System.out.println(line);
                    }
                }
                catch(IOException e)
                {
                    System.out.println("An error occurred while reading the file.");
                    e.printStackTrace();
                }
          }
          public static void filterPaymentsByFineType()
          {
            try(FileReader fr =new FileReader("payments.csv");
                BufferedReader br=new BufferedReader(fr))
                {
                    String line;
                    System.out.println("Enter fine type to filter by:");
                    Scanner sc=new Scanner(System.in);
                    String fineType=sc.nextLine();
                    while((line=br.readLine())!=null)
                    {
                        if(line.contains(fineType))
                        {
                            System.out.println(line);
                        }
                    }
                }
                catch(IOException e)
                {
                    System.out.println("An error occurred while reading the file.");
                    e.printStackTrace();
                }
            }
            public static void filterPaymentsByStudent()
            {
                try(FileReader fr =new FileReader("payments.csv");
                    BufferedReader br=new BufferedReader(fr))
                    {
                        String line;
                        System.out.println("Enter student name to filter by:");
                        Scanner sc=new Scanner(System.in);
                        String studentName=sc.nextLine();
                        while((line=br.readLine())!=null)
                        {
                            if(line.contains(studentName))
                            {
                                System.out.println(line);
                            }
                        }
                    }
                    catch(IOException e)
                    {
                        System.out.println("An error occurred while reading the file.");
                        e.printStackTrace();
                    }
            }
            public static void filterPaymentsByDate()
            {
                try(FileReader fr =new FileReader("payments.csv");
                    BufferedReader br=new BufferedReader(fr))
                    {
                        String line;
                        System.out.println("Enter date to filter by (YYYY-MM-DD):");
                        Scanner sc=new Scanner(System.in);
                        String date=sc.nextLine();
                        while((line=br.readLine())!=null)
                        {
                            if(line.contains(date))
                            {
                                System.out.println(line);
                            }
                        }
                    }
                    catch(IOException e)
                    {
                        System.out.println("An error occurred while reading the file.");
                        e.printStackTrace();
                    }
            }
            public static void filterPaymentsByTypeWithinDateRange()
            {
                try(FileReader fr =new FileReader("payments.csv");
                    BufferedReader br=new BufferedReader(fr))
                    {
                        String line;
                        System.out.println("Enter payment type to filter by:");
                        Scanner sc=new Scanner(System.in);
                        String paymentType=sc.nextLine();
                        System.out.println("Enter start date (YYYY-MM-DD):");
                        String startDate=sc.nextLine();
                        System.out.println("Enter end date (YYYY-MM-DD):");
                        String endDate=sc.nextLine();
                        while((line=br.readLine())!=null)
                        {
                            if(line.contains(paymentType) && line.contains(startDate) && line.contains(endDate))
                            {
                                System.out.println(line);
                            }
                        }
                    }
                    catch(IOException e)
                    {
                        System.out.println("An error occurred while reading the file.");
                        e.printStackTrace();
                    }
            }
             public static void updatePayment(String username, String newBalance)
        {
            try {
                File  inputFile=new File("users.txt");
                File tempFile=new File("temp.txt");
                BufferedReader br=new BufferedReader(new FileReader(inputFile));
                PrintWriter pw =new PrintWriter(new FileWriter(tempFile));
                String line;

                while((line=br.readLine())!=null)
                {
                    String[] user=line.split(",");
                    if(user[1].equals(username))
                    {
                        user[4]=newBalance;
                        pw.println(String.join(",",user));
                    }
                    else
                    {
                        pw.println(line);
                    }
                }
                br.close();
                pw.close();
                inputFile.delete();
                tempFile.renameTo(inputFile);
                FileHandler fh = new FileHandler();
                fh.updateUser(username, newBalance);
            } catch (IOException e) {
                System.out.println("An error occurred while updating the file.");
                e.printStackTrace();
            }
        } 
        public static void addPayment(String username,String amount)
        {
            try{
                File  inputFile=new File("users.txt");
                File tempFile=new File("temp.txt");
                BufferedReader br=new BufferedReader(new FileReader(inputFile));
                PrintWriter pw =new PrintWriter(new FileWriter(tempFile));
                String line;

                while((line=br.readLine())!=null)
                {
                    String[] user=line.split(",");
                    if(user[1].equals(username))
                    {
                        double currentBalance=Double.parseDouble(user[4]);
                        double paymentAmount=Double.parseDouble(amount);
                        double newBalance=currentBalance+paymentAmount;
                        user[4]=String.valueOf(newBalance);
                        pw.println(String.join(",",user));
                    }
                    else
                    {
                        pw.println(line);
                    }
                }
                br.close();
                pw.close();
                inputFile.delete();
                tempFile.renameTo(inputFile);
            } catch (IOException e) {
                System.out.println("An error occurred while updating the file.");
                e.printStackTrace();
            }
        } 
        public static void deletePayment(String username)
        {
            try{
                File  inputFile=new File("users.txt");
                File tempFile=new File("temp.txt");
                BufferedReader br=new BufferedReader(new FileReader(inputFile));
                PrintWriter pw =new PrintWriter(new FileWriter(tempFile));
                String line;

                while((line=br.readLine())!=null)
                {
                    String[] user=line.split(",");
                    if(user[1].equals(username))
                    {
                        user[4]="0";
                        pw.println(String.join(",",user));
                    }
                    else
                    {
                        pw.println(line);
                    }
                }
                br.close();
                pw.close();
                inputFile.delete();
                tempFile.renameTo(inputFile);
            } catch (IOException e) {
                System.out.println("An error occurred while updating the file.");
                e.printStackTrace();
            }
        }
}
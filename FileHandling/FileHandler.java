package FileHandling;
import java.util.UUID;
import java.io.*;
import java.util.Scanner;
public class FileHandler {
      public static void addUser(String name, String email, String password, String role, String balance) {

    String userId = generateUserId();   // Auto ID

    try (FileWriter fw = new FileWriter("users.csv", true);
         BufferedWriter bw = new BufferedWriter(fw);
         PrintWriter out = new PrintWriter(bw)) {

        out.println(userId + "," + name + "," + email + "," + password + "," + role + "," + balance);

        System.out.println("User Registered Successfully!");
        System.out.println("Generated User ID: " + userId);

    } catch (IOException e) {
        System.out.println("An error occurred while writing to the file.");
        e.printStackTrace();
    }
}
public static String generateUserId() {

    String lastId = "U000";   // default starting ID

    try (BufferedReader br = new BufferedReader(new FileReader("users.csv"))) {

        String line;

        br.readLine(); // Skip header row

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            lastId = data[0];  
        }

    } catch (IOException e) {
        System.out.println("Error reading file.");
    }

    // Extract numeric part
    int number = Integer.parseInt(lastId.substring(1));
    number++;

    // Return formatted ID
    return String.format("U%03d", number);
}
public static void authenticateUser(String username, String password) {

    try (BufferedReader br = new BufferedReader(new FileReader("users.csv"))) {

        String line;
        boolean userFound = false;

        br.readLine(); // Skip header row

        while ((line = br.readLine()) != null) {

            String[] user = line.split(",");

            String fileUsername = user[1].trim();
            String filePassword = user[3].trim();
            String role = user[4].trim();

            if (fileUsername.equals(username.trim()) &&
                filePassword.equals(password.trim())) {

                System.out.println("Login Successful!!!");

                if (role.equalsIgnoreCase("admin")) {
                    Admin admin = new Admin();
                    admin.showAdminMenu();
                }
                else if (role.equalsIgnoreCase("cashier")) {
                    Cashier cashier = new Cashier();
                    cashier.showCashierMenu();
                }
                else if (role.equalsIgnoreCase("student")) {
                    Student student = new Student();
                    student.showStudentMenu();
                }

                userFound = true;
                break;
            }
        }

        if (!userFound) {
            System.out.println("Invalid username or password.");
        }

    } catch (IOException e) {
        System.out.println("Error reading file.");
        e.printStackTrace();
    }
}
        public static void updateUser(String username, String newBalance)
        {
            try {
                File  inputFile=new File("users.csv");
                File tempFile=new File("temp.csv");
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
            } catch (IOException e) {
                System.out.println("An error occurred while updating the file.");
                e.printStackTrace();
            }
        }
        public static void viewProfile(String username)
        {
            try(FileReader fr=new FileReader("users.csv");
                BufferedReader br=new BufferedReader(fr))
                {
                    String line;
                    while((line=br.readLine())!=null)
                    {
                        String[] user=line.split(",");
                        if(user[1].equals(username))
                        {
                            System.out.println("Name: "+user[0]);
                            System.out.println("Email: "+user[1]);
                            System.out.println("Role: "+user[3]);
                            System.out.println("Balance: "+user[4]);
                            break;
                        }
                    }
                }
                catch(IOException e)
                {
                    System.out.println("An error occurred while reading the file.");
                    e.printStackTrace();
                }
        }
        public static void editProfile(String username)
        {
            try {
                File  inputFile=new File("users.csv");
                File tempFile=new File("temp.csv");
                BufferedReader br=new BufferedReader(new FileReader(inputFile));
                PrintWriter pw =new PrintWriter(new FileWriter(tempFile));
                String line;

                while((line=br.readLine())!=null)
                {
                    String[] user=line.split(",");
                    if(user[1].equals(username))
                    {
                        Scanner sc=new Scanner(System.in);
                        System.out.println("Enter new name:");
                        user[0]=sc.nextLine();
                        System.out.println("Enter new email:");
                        user[1]=sc.nextLine();
                        System.out.println("Enter new password:");
                        user[2]=sc.nextLine();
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
                System.out.println("An error occurred while editing the profile.");
                e.printStackTrace();
            }
        }

}

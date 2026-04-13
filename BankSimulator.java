import java.util.Scanner;
public class BankSimulator{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your Name :");
        String name = scanner.nextLine();
        System.out.print("Your Current Balance :");
        double balance = scanner.nextDouble();
        System.out.print("What's Your amount :");
        double amount = scanner.nextDouble();
        System.out.print("What is your choice :");
        int choice = scanner.nextInt();
        if (choice != 1 && choice !=2){
            System.out.println("Invaild Choice");
        }
        if (choice == 1){
            double Final = balance + amount;
            System.out.println("Account Summary");
            System.out.println("------------------------");
            System.out.println("Name :" + name);
            System.out.println("Final Balance :" + "$" + Final);
        }
        if (choice == 2){
            double Final = balance -  amount;
            if (balance < amount){
                System.out.print("Not Sufficient Funds");
            }
            else if (balance >= amount){
                System.out.println("Account Summary");
                System.out.println("-----------------------");
                System.out.println("Name :" + name);           
                System.out.println("Final Balance :" + "$" + Final);
            }
                
        }
    scanner.close();
    }
}
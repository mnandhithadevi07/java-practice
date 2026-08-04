import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your 4 digit password: ");
        int pin = sc.nextInt();
        if(pin != 1234){
            System.out.println("Invalid pin");
        }
        else {
            System.out.println("====== ATM MENU =====");
            System.out.println("1.Check Balance: ");
            System.out.println("2.Deposit Money");
            System.out.println("3.Withdrawal Money: ");
            System.out.println("4.Exit");
            System.out.println("Enter your Choice: ");
        }
            int choice = sc.nextInt();
            int balance = 5000;

        switch(choice){
            case 1:
              System.out.println("Balance: "+balance);
              break;
            case 2:
                System.out.println("Enter amount to Deposit: ");
                float money = sc.nextFloat();
                System.out.println("Amount Deposited Succesfully");
                System.out.println("Current Balance: "+(balance+money));
                break;
            case 3:
                System.out.println("Enter Amount to Withdrawal: ");
                float withdrawal = sc.nextFloat();
                if (withdrawal <= balance){
                    balance -= withdrawal;
                    System.out.println("Withdrawal Succesful!");
                    System.out.println("Remaining Amount: "+balance);
                }
                else{
                    System.out.println("Insufficient Balance!");
                }
                break;
            case 4:
                System.out.println("Thank You Using Our ATM");
                break;
            default:
                System.out.println("Invalid Choice!");

        }
        sc.close();


    }
}
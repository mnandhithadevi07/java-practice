import java.util.Scanner;
public class Narcissisticnumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an Number: ");
        int num = sc.nextInt();
        int original = num;
        int digit;
        int sum=0;
        while(num > 0){
            digit = num % 10;
            sum = sum+(digit*digit*digit);
            num/=10;
        }
        if(original == sum){
            System.out.println("ARMSTRONG NUMBER");
        }
        else{
            System.out.println("NOT ARMSTRONG NUMBER");
        }
        sc.close();
    }
}
import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int num = sc.nextInt();
        int sum=0;
        int digit ;
        int original = num;
        while (num != 0){
            digit = num % 10;
            sum = sum + (digit * digit * digit);
            num /= 10;
        }
        if (sum == original){
            System.out.println("The Number is Armstrong");
        }
        else{
            System.out.println("The Number is Not Armstrong");
        }
        sc.close();
    }
}

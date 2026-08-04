import java.util.Scanner;
public class Primenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();
        boolean isprime=true;
        for(int i=2;i<n;i++){
            if(n%i == 0){
                isprime = false;
            }
        }
        if(isprime){
            System.out.println("Prime Number");
        }
        else{
            System.out.println("Composite Number");
        }
        }
    }
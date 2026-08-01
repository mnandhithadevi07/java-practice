import java.util.Scanner;
public class Randomnumber {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int a=34;
        int r=0;
        while (r != a) {
            System.out.println("Enter your guess: ");
            r = sc.nextInt();
            if (r < a) {
                System.out.println("Too low!! Try again");
            } else if (r > a) {
                System.out.println("Too high!! Try again");
            } else {
                System.out.println("Congratulations! You guessed the correct number");
            }
        }
        sc.close();

    }
}

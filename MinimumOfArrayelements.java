import java.util.Scanner;
public class MinimumOfArrayelements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter the Elements: ");
        int i;
        int min = arr[0];
        for (i = 1; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("The Minimum Element is: "+min);
        sc.close();
    }
}
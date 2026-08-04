import java.util.Scanner;
public class MaximumOfArrayelements {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] b = new int[4];
        System.out.println("Enter the Elements: ");
        int i;
        int max=b[0];
        for(i=1;i<b.length;i++){
            b[i] = sc.nextInt();
            if (b[i] > max) {
                max = b[i];
            }
        }
        System.out.println("The Maximum Element is: " + max);

        sc.close();
    }
}

import java.util.Scanner;
public class Firstarrayprogram {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr=new int[5];
        System.out.println("Enter The Array Elements: ");
        for(int i=0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.println("The array elements are:" + arr[i]);
        }
        sc.close();
    }
}

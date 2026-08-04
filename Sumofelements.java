import java.util.Scanner;
public class Sumofelements {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        float[] arr=new float[5];
        System.out.println("Enter the elements: ");
        double sum=0;
        int i;
        int avg=0;
        for(i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            sum += arr[i];
            avg= (int) sum/arr.length;
        }
        System.out.println("The Sum of the Elemnts: "+sum);
        System.out.println("The Average of the Elements: "+avg);
        sc.close();
    }
}
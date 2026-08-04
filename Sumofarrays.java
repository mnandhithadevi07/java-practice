import java.util.Scanner;
public class Sumofarrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int[] a=new int[5];
        System.out.println("Enter 5 elements to Sum: ");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        for(int i=0;i<a.length;i++){
             sum += a[i];
        }
        System.out.println("The Sum of the Array Elements are: "+sum);
        sc.close();
    }
}

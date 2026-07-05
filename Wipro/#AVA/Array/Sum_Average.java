import java.util.Scanner;
public class Sum_Average {
    public static void main(String[] args){
        int n,sum=0;
        float average;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Size of array:");
        n=s.nextInt();
        int a[]= new int[n];
        System.out.println("Enter the all elements of the array:");
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
            sum=sum+a[i];
        }
        System.out.println("sum="+sum);
        average=(float)sum/n;
        System.out.println("average="+average);
    }
    
}

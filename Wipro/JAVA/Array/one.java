package Array;
import java.util.Scanner;

 class one {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
         int a[]=new int[5];
         System.out.println("Enter the Element:");
        for(int i=0; i<5;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<5;i++)
        {
        System.out.println(a[i]);
        }
    }
    
}

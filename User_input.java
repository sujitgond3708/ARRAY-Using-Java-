import java.util.*;
public class User_input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the"+" "+ + n +" " +"value");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Array output is:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+","+"");
        }

    }
}

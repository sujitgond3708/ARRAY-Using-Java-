import java.util.*;
public class Versh_n {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the"+" "+ n +" "+"number");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("print riverus number");
        for(int i=n-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}

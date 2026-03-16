import java.util.*;
public class Find_Even_Odd_n {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the"+" "+ + n +" " +"value");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array output is:");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+",");
        }
        int Even=0;
        int Odd=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]%2==0){
                Even++;
            }
            else{
                Odd++;
                
            }
        }
        System.out.println("All Even Number in Array is:"+Even);
        System.out.println("All Odd Number of Array is:"+Odd);

    }
}

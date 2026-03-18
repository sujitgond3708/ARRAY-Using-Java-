import java.util.Scanner;

public class Auto_reverse_n {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int[] arr = new int[n];

        // Auto fill array
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        // Normal order
        System.out.println("Normal Order:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Reverse order
        System.out.println("\nReverse Order:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
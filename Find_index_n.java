import java.util.*;

public class Find_index_n {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the number to be searched:");
        int find = sc.nextInt();

        int loc = -1;

        for(int i = 0; i < n; i++) {
            if(arr[i] == find) {
                loc = i;
                break; // remove this if you want all occurrences
            }
        }

        if(loc != -1) {
            System.out.println("Element found at index " + loc);
        } else {
            System.out.println("Element not found");
        }
    }
}
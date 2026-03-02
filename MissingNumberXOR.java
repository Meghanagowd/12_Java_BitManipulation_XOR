
import java.util.Scanner;

public class MissingNumberXOR {

    public static int findMissing(int[] arr) {

        int n = arr.length;
        int xor = 0;

        // XOR all numbers from 0 to n
        for(int i = 0; i <= n; i++) {
            xor ^= i;
        }

        // XOR all elements of array
        for(int i = 0; i < n; i++) {
            xor ^= arr[i];
        }

        return xor;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size (n): ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int missing = findMissing(arr);

        System.out.println("Missing Number: " + missing);

        sc.close();
    }
}
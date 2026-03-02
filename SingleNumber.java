import java.util.Scanner;

public class SingleNumber {

    public static int findSingle(int[] arr) {

        int result = 0;

        for(int i = 0; i < arr.length; i++) {
            result ^= arr[i];   // XOR operation
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int single = findSingle(arr);

        System.out.println("Single Number: " + single);

        sc.close();
    }
}
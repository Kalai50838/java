import java.util.Scanner;

public class sumaverageofarray {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int N = obj.nextInt();
        int[] arr = new int[N];
        int sum = 0;

        // Input elements and calculate sum
        System.out.println("Enter " + N + " integers:");
        for (int i = 0; i < N; i++) {
            arr[i] = obj.nextInt();
            sum += arr[i];
        }

        double average = (double) sum / N;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }
}

import java.util.Scanner;

public class avarage {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter how many numbers you want to average:");
        int n = obj.nextInt();

        double sum = 0;

        System.out.println("Enter " + n + " numbers:");

        for (int i = 1; i <= n; i++) {
            double num = obj.nextDouble();
            sum = sum + num;
        }

        double average = sum / n;

        System.out.println("Average = " + average);
    }
}

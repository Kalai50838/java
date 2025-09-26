import java.util.Scanner;
public class fibonacciRecursion {
    public static int fibonacci(int n) {
        if(n==0){
            return 0;
        }else if(n==1){
            return 1;
        }else{
            return fibonacci(n-1)+fibonacci(n-2);
        }
    }

    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter Number:");
        int n=obj.nextInt();
        int result=fibonacci(n);
        System.out.println(result);
    }
}

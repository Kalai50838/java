import java.util.Scanner;
public class recursion2 {
    public static int sum(int n) {
        if(n==0){
          return 0;
        }
        else{
            return n+sum(n-1);
        }
    }

    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter Number:");
        int  n=obj.nextInt();
          int result= sum(n);
        System.out.print(result);
    }
}

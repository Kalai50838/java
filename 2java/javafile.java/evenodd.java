import java.util.Scanner;
public class EvenOdd{
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Take a integer input number:");
        int number =obj.nextInt();
        if(number>0){
            if(number%2==0){
                System.out.println("positive even");
                if(number<0){
                    System.out.println("Negative number");
                }
            }
            else{
                System.out.println("positive odd");
            }
        }
        else{
            System.out.println("Zero");
        }
    }
}


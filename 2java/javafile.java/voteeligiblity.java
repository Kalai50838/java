import java.util.Scanner;
public class voteeligiblity {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("enter a number");
        int num=obj.nextInt();
        if(num>=18){
            System.out.println("Eligible to vote");
        }
        else{
            System.out.println("Not eligible to vote");
        }
    }
}

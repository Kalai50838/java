import java.util.Scanner;
public class positivenegative {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("enter a number");
        int num=obj.nextInt();
        if(num>=0){
            System.out.println("positive Number");
        }
        else{
            System.out.println("negative number");
        }
    }
}

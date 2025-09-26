import java.util.Scanner;
public class passfail {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a Number");
        int marks=obj.nextInt();
        if(marks>=40){
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }
    }
}


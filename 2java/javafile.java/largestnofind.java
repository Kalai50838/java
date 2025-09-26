import java.util.Scanner;
public class largestnofind{
    public static void main(String[]args){

        Scanner obj=new Scanner(System.in);
        System.out.println("enter first number");
        int a=obj.nextInt();
        System.out.println("enter second  number");
        int b=obj.nextInt();
        if(a>b){
            System.out.println(" first no is largest number");
        }
        else if(b>a){
            System.out.println("second no is largest number");
        }
        else{
            System.out.println("both numbers are equal");
        }
    }
}

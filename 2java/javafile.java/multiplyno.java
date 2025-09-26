import java.util.Scanner;
public class multiplyno {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter Number ");
        int a=obj.nextInt();
        if(a%3==0 && a%7==0){
            System.out.println("multiple of 3 and 7");
        }
        else{
            System.out.println("No output");
        }
    }
}

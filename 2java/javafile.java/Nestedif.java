import java.util.Scanner;
public class Nestedif {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter first number:");
        int a=obj.nextInt();
        System.out.println("enter second number:");
        int b=obj.nextInt();
        System.out.println("enter third number:");
        int c=obj.nextInt();

        if(a>=b){
            if(a>=c){
                System.out.println("largest number "+a);
            }else{
                System.out.println("largest number "+c);
            }
        }else{
            if(b>=c){
                System.out.println("largest number "+b);
            }else{
                System.out.println("largest number "+c);
            }
        }
    }
}

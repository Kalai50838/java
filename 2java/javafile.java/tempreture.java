import java.util.Scanner;
public class tempreture {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a Number");
        int tempreture=obj.nextInt();
        if(tempreture>30){
            System.out.println("Hot day");
        }
        else{
            System.out.println("cool day");
        }
    }
}

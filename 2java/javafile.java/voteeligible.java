import java.util.Scanner;
public class voteeligible {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Take a input number:");
        int age =obj.nextInt();
        if(age>=18){
            if(age>=25){
                System.out.println("Eligible to contest Election");
            }
            else{
                System.out.println("Eligible to Vote");
            }
        }
        else{
            System.out.println("Not Eligible");
        }
    }
}

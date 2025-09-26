import java.util.Scanner;
public class year {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a Number");
        int year=obj.nextInt();
        if(year==2025){
            System.out.println("This is present year");
        }
        else if(year<=2025){
            System.out.println("This is past year");
        }
        else {
            System.out.println("Welcome to the future");
        }

    }
}



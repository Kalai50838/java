import java.util.Scanner;
public class leapyear {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter a year");
        int year=obj.nextInt();
        if(year%4==0){
            System.out.println("leap year");
    }
        else{
            System.out.println("Not a leap year");
        }
    }
}

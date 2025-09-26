import java.util.Scanner;
public class leapyearcheck {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Take a year:");
        int year=obj.nextInt();
        if(year%4==0){
            if(year%100==0){
                if(year%400==0){
                    System.out.println("leap year");
                }else{
                    System.out.println("Not a leap year");
                }
            }
            else{
                System.out.println("leap year");
            }
        }
        else{
                System.out.println("Not a leap year");
        }
    }
}

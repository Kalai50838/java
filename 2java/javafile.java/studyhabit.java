import java.util.Scanner;
public class studyhabit{
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a Number");
        int hour=obj.nextInt();
        if(hour>=2){
            System.out.println("Good study habit");
        }
        else{
            System.out.println("You need to study more");
        }
    }
}



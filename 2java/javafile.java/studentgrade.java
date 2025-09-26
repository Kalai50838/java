import java.util.Scanner;
public class studentgrade {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter marks number :");
        int marks=obj.nextInt();
        if(marks>=92){
            if(marks>=75) {
                System.out.println("Grade A");
            }else{
                System.out.println("Grade B");
            }
        }else{
            if(marks>=50) {
                System.out.println("Grade B");
            }else{
                System.out.println("Fail");
            }
        }
    }
}

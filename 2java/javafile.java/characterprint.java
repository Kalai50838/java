import java.util.Scanner;
public class characterprint {
    public static void main(String[] args) {
        Scanner obj= new Scanner(System.in);
        System.out.println("Enter a letter");
        char ch=obj.next().toUpperCase().charAt(0);

        for(char i='A'; i<=ch;i++){
                System.out.print(i+" ");
        }
    }
}

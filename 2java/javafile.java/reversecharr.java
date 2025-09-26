import java.util.Scanner;
public class reversecharr{
    public static void main(String[] args) {
        Scanner obj= new Scanner(System.in);
        System.out.println("Enter a letter");
        char n=obj.next().toUpperCase().charAt(0);

        for(char ch=n; ch>='A';ch--){
            System.out.print(ch+" ");
        }
    }
}

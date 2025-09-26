import java.util.Scanner;
public class vowelcheck {
    public static void main(String[]args){
        Scanner obj =new Scanner(System.in);
        System.out.println("ENTER VOWEL CHARACTER");
        char character=obj.next().charAt(0);

        if(character=='a'|| character=='e' || character=='i' || character=='o' ||character =='u'){
            System.out.println("Vowel");
        }
        else{
            System.out.println("No output");
        }
    }
}

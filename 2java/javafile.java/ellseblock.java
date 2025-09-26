import java.util.Scanner;
public class ellseblock {
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        System.out.println("isRainy(true/false)");
boolean condition=obj.nextBoolean();
        if(condition){
            System.out.println("Take an umbrella");
        }
        else{
            System.out.println("Lets go for a walk");
        }
    }
}

import java.util.Scanner;
class conditional {
    public static void main(String[]args){

        System.out.println("Enter password");
        Scanner obj =new Scanner(System.in);
        String password=obj.nextLine();
        if(password.equals("admin123")){
            System.out.println("Access Granted");
        }
        else{
            System.out.println("No output");
        }


    }
}

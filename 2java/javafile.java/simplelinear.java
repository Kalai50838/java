import java.util.Scanner;
public class simplelinear {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter size of array");
        int n=obj.nextInt();
        int [] arr=new int[n];

        System.out.print("enter array number");
        for(int i=0;i<n;i++){
            arr[i]=obj.nextInt();
        }
        System.out.print("FINDING NUMBER");
        int a=obj.nextInt();

        boolean found=false;
        for(int i=0;i<n;i++){
            if(arr[i]==a){
                System.out.print("found at index"+i);
                found=true;
                break;
            }
        }
        if(!found){
            System.out.print("not found");
        }

    }
}

import java.util.Scanner;
public class acceptAndprintArray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.print("Accept n number from the user :");
        int N=obj.nextInt();
        int []arr=new int[N];
        for(int i=0;i<N;i++){
         arr[i]=obj.nextInt();
        }
        for(int i=0;i<N;i++){
            System.out.print(arr[i]+" ");

        }


  }
}

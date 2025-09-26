import java.util.Scanner;
public class EvenNoArray {
    public static void main(String[] args) {
        Scanner obj= new Scanner(System.in);
        System.out.print("Enter user input:");
        int N=obj.nextInt();
        int[] arr=new int[N];

        for(int i=0;i<N;i++){
            arr[i]=obj.nextInt();
        }
        int count=0;
        for(int i=0;i<N;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        System.out.println("Counts the number of even number"+count);
    }
}

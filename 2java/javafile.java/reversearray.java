import java.util.Scanner;
public class reversearray {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int N=obj.nextInt();
        int [] arr=new int[N];
        for(int i=0;i<N;i++){
            arr[i]=obj.nextInt();
        }
        for(int i=N-1;i>=0;i--){
            System.out.print(arr[i]+" ");

        }

    }
}


import java.util.Scanner;
public class recursion3 {
    public static int findMax(int arr[],int n) {
        if(n==1){
            return arr[0];
        }
        else{
            return Math.max(arr[n-1],findMax(arr,n-1));
        }
    }
    public static void main(String[] args) {
         Scanner obj=new Scanner(System.in);
         System.out.print("Enter Number:");
         int n=obj.nextInt();
         int[] arr=new int[n];
         for(int i=0;i<n;i++){
             arr[i]=obj.nextInt();
         }
         int result=findMax(arr,n);
         System.out.println("Maximum number="+result);
    }
}

import java.util.Scanner;
public class maxarrayelement {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.print("enter elements:");
        int num=obj.nextInt();
        int[] arr=new int[num];

        for(int i=0;i<num;i++) {
            arr[i] = obj.nextInt();
        }
            int max=arr[0];
        for(int i=0;i<num;i++){
            if(arr[i]>max){
                max=arr[i];

           }
        }System.out.print("maximum element:"+max);
    }
}

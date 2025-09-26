public class simplelinearfun {
    public static int Linear(int []arr,int num) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
               return 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int []indexvalue={10,20,7,9,25};
        int result=Linear(indexvalue,25);
        if (result == -1) {
            System.out.println("Number not found.");
        } else {
            System.out.println("Number found at index " + result);
        }
    }
}

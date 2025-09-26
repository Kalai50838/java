public class linearprogram {
    public static int LinearSearch(int [] array,int key) {
        for(int i=0;i<array.length;i++) {
            if (array[i] == key) {
                return i;
            }
        }
            return -1;
        }
        public static void main(String[] args){
           int[] number={5,10,12,8,7};
           int key=12;
           int result=LinearSearch(number,key);
           if(result== -1){
               System.out.println("key not found:");
           }else{
               System.out.println("key found"+result);
           }
        }
    }


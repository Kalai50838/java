public class recursion4 {
    public static String reverse(String str) {
        if(str.length()==0){
            return "";
        }
        else{
            return reverse(str.substring(1))+str.charAt(0);

        }
    }
        public static void main(String[]args){

             System.out.print(reverse("Rohit"));
        }
    }


public class methodoverloading {

    public static String welcome() {
        return "Hello, welcome to Java";
    }

    public static String welcome(String name) {
        return "Hello, " + name + ", welcome to Java";
    }

    public static void main(String[] args) {
        String mes = welcome();
        System.out.println(mes);

        String mes2 = welcome("Amit");
        System.out.println(mes2);
    }
}

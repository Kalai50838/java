public class makingobject {
    String name;
    int age;

    void display(int a,int b){
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("add:"+a+b);
    }
}
class main{
    public static void main(String[] args) {
        makingobject s1=new makingobject();
        s1.name="rohit";
        s1.age=23;
        s1.display(5,6);
    }
}


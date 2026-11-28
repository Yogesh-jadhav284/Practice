package Static;

public class Static1 {
    static int age;
    static {
        age = 18;
        System.out.println("this is loadiing even before main");
    }
    public static void main(String[] args) {


        System.out.println("after static method");
    }
}

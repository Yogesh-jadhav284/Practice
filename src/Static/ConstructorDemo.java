package Static;
class Demo{
    int age;
    Demo(){
        age = 18;
        System.out.println("Default constructor");
    }
    Demo(int age){
        this.age = age;
        System.out.println("hi from param cons");
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Demo demo = new Demo();
        Demo demo1 = new Demo(28);

    }
}


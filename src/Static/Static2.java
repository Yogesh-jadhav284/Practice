package Static;
class  Alpha{
    static  int num1;
    int num2;
    static{
        System.out.println("static block");
    }
    {
        System.out.println("non static block");
    }
    Alpha(){
        num2 = 5;
        System.out.println( "Alpha constructor");
    }
    static  void disp(){
        System.out.println("static disp method");
        System.out.println(num1);
    }
    void disp1(){
        System.out.println("non stati cdisp method");
        System.out.println(num1);
        System.out.println(num2 );
    }

}

public class Static2 {

public static void main(String[] args){
    System.out.println("main method");
    Alpha.disp();
    Alpha alpha = new Alpha();
    alpha.disp1();
}

}

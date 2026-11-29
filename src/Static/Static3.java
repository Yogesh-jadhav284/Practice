package Static;

class Detail
{
    int age;
    static int count;

    Detail(){
        System.out.println("hi from non default consturctor");
        count++;
    }
    Detail(int age){
        this.age = age;
        System.out.println("hi from params constrctor");
        count++;
    }
}
public class Static3 {

    public static void main(String[] args){
        Detail demo = new Detail();
        Detail demo1 = new Detail();
        Detail demo2 = new Detail();

        Detail demo3 = new Detail(18);
        Detail demo4 = new Detail(20);
        Detail demo5 = new Detail(30);

    }
}

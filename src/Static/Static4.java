package Static;

import java.util.Scanner;

class Farmer{
    float pa;
    float td;
    float si;
    static float ri;
    static {
    ri = 5.4f;
    }
    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the loan amount required");
        pa = sc.nextFloat();
        System.out.println("enter the time rquired in years to repay");
        td = sc.nextFloat();
    }
    void findSI(){
        si = (pa*td*ri)/100f;

    }
    void dispSI(){
        System.out.println( "the SI is : "+ si);
    }


}
public class Static4 {
    public static void main(String[] args){
        System.out.println("Farmer Loan APP");
        Farmer farmer1 = new Farmer();
        Farmer farmer2 = new Farmer();
        Farmer farmer3 = new Farmer();
        System.out.println("loan details for Farmer1");
       farmer1.input();;
       farmer1.findSI();
       farmer1.dispSI();
        System.out.println("loan details for Farmer2");
        farmer2.input();;
        farmer2.findSI();
        farmer2.dispSI();
        System.out.println("loan details for Farmer3");
        farmer3.input();;
        farmer3.findSI();
        farmer3.dispSI();
    }
}

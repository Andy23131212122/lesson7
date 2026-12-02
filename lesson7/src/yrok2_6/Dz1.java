package yrok2_6;

public class Dz1 {

    void show1(){
        System.out.println("Объект 1");
    }
    void show2(){
        System.out.println("Объект 2");
    }

    public static void main(String[] args) {
        Dz1 c = new Dz1();//можно 8 объектов создать и на 6 из них присвоить null
        c = new Dz1();
        c = new Dz1();
        c = new Dz1();
        c = new Dz1();
        c = new Dz1();
        c = new Dz1();
        Dz1 c2 = new Dz1();
        c.show1();;
        c2.show2();;
    }
}
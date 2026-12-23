package yrok2_6;
/**
public class Dz2_3 {
}
class Test1 {
    int a = 1;
    static int a = 2; // тут ошибка, повторная переменная а

    void abc(int a) {
        System.out.println(a);
        System.out.println(this.a);
    }

    public static void main(String[] args) {
        Test1 t = new Test1();
        t.abc(3);
    }
}
*/
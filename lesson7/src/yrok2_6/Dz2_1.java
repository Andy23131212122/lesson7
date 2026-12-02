package yrok2_6;

public class Dz2_1 {
}
class Test2 {
    int a = 1;
    static int b = 2;

    static void abc(final int a) {
        System.out.println(a);
        System.out.println(Test2.b);
    }

    public static void main(String[] args) {
        abc(5);
    }
}
// тут я верно вычислил а=5, b=2

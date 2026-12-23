package perviy;

public class matematika {

    public double Area(double a, double h) {
        double St;
        St = a * h * 0.5;
        return St;
    }

    public double Area(int a, int b) {
        double Sp;
        Sp = a * b;
        return Sp;
    }
}
class matematikaTest1{
    void main() {
        matematika S = new matematika();
        System.out.println(S.Area(3.5,4.2));
        System.out.println(S.Area(3,3));
        System.out.printf("%.1f%n",S.Area(3.5,4.2)); // "%.1f%n"
    }
}




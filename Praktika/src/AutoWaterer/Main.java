package AutoWaterer;

public class Main {
    public static void main(String[] args) {
        AutoWaterer aw = new AutoWaterer("gav");
        System.out.println(aw.status());
        System.out.println();
        aw.dispense(200);
        System.out.println();
        aw.dispense(500);
        System.out.println();
        System.out.println(aw.status());
        System.out.println();
        aw.toggleNight(true);
        aw.toggleNight(false);
        System.out.println();
        System.out.println(aw.status());
        System.out.println();
        aw.refill(100);
        System.out.println(aw.status());

    }
}

package SmartFishFeeder;

public class Main {
    public static void main(String[]args){
        SmartFishFeeder feeder = new SmartFishFeeder("Гостиная");

        System.out.println(feeder.status());          // статус: активна
        feeder.dispense(30);                          // успех
        feeder.dispense(80);                          // лимит превышен (30+80 > 100)
        feeder.refill(600);                           // максимум 600 (500+600 > 600)
        feeder.toggleFeeding(false);                  // блокируем
        System.out.println(feeder.status());          // статус: заблокирована
        }
}


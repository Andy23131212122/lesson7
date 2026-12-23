package SmartFishFeeder;

public class SmartFishFeeder {

    String tankName;
    int foodLevel=500;
    final int  dailyLimit = 100;
    int givenToday;
    boolean isFeedingAllowed=true;
    final int maxCapacity=600;

    public SmartFishFeeder (String tankName){
        this.tankName=tankName;
    }

    public boolean dispense(int amount){
        if(amount <= 0){
            return false;
        }
        if(!isFeedingAllowed){
            return false;
        }
        if(foodLevel < amount){
            return false;
        }
        if(givenToday + amount > dailyLimit){
            return false;
        }
        foodLevel-=amount;
        givenToday+=amount;
        System.out.println((tankName + ": выдано " + amount + " г. Сегодня всего: " + givenToday + " г."));
        return true;
    }

    public void toggleFeeding(boolean allowed) {
        this.isFeedingAllowed = allowed;
        if (!allowed) {
            givenToday = 0;
            System.out.println(tankName + ": кормушка заблокирована. Лимит сброшен.");
        } else {
            System.out.println(tankName + ": кормушка включена. Можно кормить.");
        }
    }

    public boolean refill(int amount){

        if(amount<=0){
            return false;
        }
        if(foodLevel + amount > maxCapacity){
            System.out.println("Максимальный объем 600");
            return false;
        }
        else{
            foodLevel+=amount;
            System.out.println("Досыпали: "+amount+". Сейчас: "+foodLevel);
            return true;
        }
    }

    public String status(){
        String currentStatus;
        if(isFeedingAllowed){
            currentStatus="активна";
        } else {currentStatus="заблокирована";}
        return "Аквариум"+tankName+" : корма "+foodLevel+" г, выдано сегодня " +
                +givenToday+" из "+dailyLimit+" г, статус: "+currentStatus;
    }

}

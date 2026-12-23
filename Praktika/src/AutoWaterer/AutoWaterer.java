package AutoWaterer;

public class AutoWaterer {
    String petName;
    int currentLevel=1000;
    int dailyLimit=600;
    int givenToday;
    boolean isNight; //по умолчанию false

    AutoWaterer(String petName){
        this.petName=petName;
    }

    void toggleNight(boolean isNightTime){
        this.isNight = isNightTime; //только junior пишут isNight==true
        if(isNight){ //можно было isNight==true, но if принимает boolean и сам вычислит либо true либо false
            System.out.println(petName+" наступила ночь. Выдача воды приостановлена");
            givenToday=600;
        }
        else{System.out.println(petName+" наступило утро. Лимит сброшен, можно поить.");
            givenToday=0;}
    }

    void dispense(int amount) {
        if (isNight) {
            System.out.println(petName + " сейчас ночь выдача запрещена");
        } else if (currentLevel < amount) {
            System.out.println(petName + " недостаточно воды в резервуаре: есть " + currentLevel + " мл, нужно " + amount + " мл");
        } else if (givenToday + amount > dailyLimit) {
            System.out.println(petName + " дневной лимит превышен: выдано " + givenToday + "мл из " + dailyLimit + " мл.");
        } else {
            currentLevel = currentLevel - amount;
            givenToday = givenToday + amount;
            System.out.println(petName + " выдано" + amount + " мл. Сегодня всего: " + givenToday + " мл.");
        }
    }
    void refill(int amount){
        if(currentLevel+amount<=1200){
            currentLevel+=amount;
            System.out.println(petName+" долили "+givenToday+" мл. Теперь в резервуаре: "+currentLevel+ " мл.");
        }

    }
    public String status(){
        String timeOfDay = isNight ? "ночь" : "день";
        return "Поилка для " +petName+" , в резервуаре: "+currentLevel+" мл, выдано сегодня: "+givenToday+" из "+dailyLimit+" мл, сейчас: "+timeOfDay;
    }



    }


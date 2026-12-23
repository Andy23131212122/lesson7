import CoffeeMaker.CoffeeMaker;

public static void main(String[]args){
    CoffeeMaker cm=new CoffeeMaker("key");
    cm.pour(250);
    cm.refill(127);
    System.out.println(cm.status());
}


package yrok2_8;

public class Car_Dz {
    String color;
    String engine;
    int doors;
//сделал по примеру из урока, а без примера вряд ли сделал бы
    Car_Dz(String color, String engine, int doors){
        this.color=color;
        this.engine=engine;
        this.doors=doors;
    }
}
class carTest{
    public static void changeDoors(Car_Dz d4){
        d4.doors=4;
    }
    public static void changeColor(Car_Dz c1, Car_Dz c2){
        Car_Dz c100000000000000=c1;
        c1=c2;
        c2=c100000000000000;
        System.out.println(c1.color+" - это копия c1 внутри метода changeColor");
    }
public static void main(String[]args){
    Car_Dz car1=new Car_Dz("red"," V6 ",3);
    Car_Dz car2=new Car_Dz("Silver"," 4g18 ",5);
    System.out.println("Исходные параметры машин");
    System.out.println("Car1- color:"+car1.color+" engine:"+car1.engine+" doors:"+car1.doors);
    System.out.println("Car2- color:"+car2.color+" engine:"+car2.engine+" doors:"+car2.doors);
    System.out.println();
    changeDoors(car1);
    System.out.println("кол-во дверей car1 изменилось с 3 на "+car1.doors);
    System.out.println();
    changeColor(car1,car2);
    System.out.println();
    System.out.println("оригиналы color car1:"+car1.color+" и color car2:"+car2.color);
}
}

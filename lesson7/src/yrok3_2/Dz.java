package yrok3_2;
public class Dz {
    static void Month(int a){
        switch(a){
        case 1: System.out.println("январь - 31 день"); break;
        case 2: System.out.println("февраль - 28 дней");break;
        case 3: System.out.println("3й месяц март - 31 день");break;
        case 4: System.out.println("апрель - 30 дней");break;
        case 5: System.out.println("май - 31 день");break;
        case 6: System.out.println("июнь - 30 дней");break;
        case 7: System.out.println("июль - 31 день");break;
        case 8: System.out.println("август - 31 день");break;
        case 9: System.out.println("сентябрь - 30 дней");break;
        case 10: System.out.println("октябрь - 31 день");break;
        case 11: System.out.println("ноябрь - 30 дней");break;
        case 12: System.out.println("декабрь - 31 день");break;
        default: System.out.println("Такого месяца нет");
        }
}
public static void main(String[]args){
        Month(12);
}
}

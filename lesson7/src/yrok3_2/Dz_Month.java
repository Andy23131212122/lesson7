package yrok3_2;
public class Dz_Month {
    static void printDays(int Month){
        switch(Month){
            case 1, 3, 5, 7, 8, 10, 12 -> System.out.println("31 день");
            case 4, 6, 9, 11 -> System.out.println("30 дней");
            case 2 -> System.out.println("28 дней");
            default -> System.out.println("Такого месяца нет");
        }
}
public static void main(String[]args){

        printDays(12);
        printDays(13);
        printDays(0);
        printDays(-1);

}
}

/*      case 1: System.out.println("январь - 31 день");
        case 3: System.out.println("3й месяц март - 31 день");
        case 5: System.out.println("май - 31 день");
        case 7: System.out.println("июль - 31 день");
        case 8: System.out.println("август - 31 день");
        case 10: System.out.println("октябрь - 31 день");
        case 12: System.out.println("декабрь - 31 день");break;
        case 4: System.out.println("апрель - 30 дней");
        case 6: System.out.println("июнь - 30 дней");
        case 9: System.out.println("сентябрь - 30 дней");
        case 11: System.out.println("ноябрь - 30 дней");break;
        case 2: System.out.println("февраль - 28 дней");break;
        default: System.out.println("Такого месяца нет");

        case 1:
    case 3:
    case 5:
    case 7:
    case 8:
    case 10:
    case 12:
        System.out.println("31 день");
        break;
    case 4:
    case 6:
    case 9:
    case 11:
        System.out.println("30 дней");
        break;
    case 2:
        System.out.println("28 дней");
        break;
    default:
        System.out.println("Такого месяца нет");
        */
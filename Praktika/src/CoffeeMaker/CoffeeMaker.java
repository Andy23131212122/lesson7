package CoffeeMaker;

public class CoffeeMaker {
    String brand;
    int waterLevel=0;
    public CoffeeMaker(String brand){
        waterLevel = 500;
        this.brand=brand;
    }

    public void pour(int amount){
        if(waterLevel>amount){
            waterLevel=waterLevel-amount;
            System.out.println(brand+" налито "  +amount  +  " мл");
        }
        }

    public void refill(int amount){
        waterLevel=waterLevel+amount;
        if(waterLevel<=1000){
            System.out.println(brand+" долили "  +amount  +  " мл. Теперь воды: " +waterLevel +" мл.");
        }
        else {waterLevel=1000;
            System.out.println(brand+" долили до 1000 мл. и убрали лишнее."  +amount +  " мл.  Теперь воды: " +waterLevel +" мл.");
        }
    }


    public String status(){
        return "Кофейник "+brand+", воды: "+ waterLevel +" мл";
    }
}
/**
 * class CoffeeMaker, у него должно быть
 * String brand;
 * int waterLevel; (уровень воды в мл. изначально 0)
 * конструтор принимает и сразу заливает 500 мл воды.
 *
 * метод pour(int amount): наливает amount мл.и уменьшает воду.
 * Если хватает - выводит:[<марка>] налито <amount> мл и уменьшает воду.
 * Если не хватает воды, и ничего не мешает.
 *
 * Метод refill (int amount): добавляет воду(но не более 1000 мл максимум)
 * выводит [<марка>] долили <amount> мл. Теперь воды: <текущий уровень> мл.
 *
 * метод status(): возвращает строку вида: Кофейник <марка>, воды: <уровень> мл.
 * В классе Main создает койник, сделай пару наливаний, попробуй налить больше, чем есть, потом долей и проверь статус.
 */
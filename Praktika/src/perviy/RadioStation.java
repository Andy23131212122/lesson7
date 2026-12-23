package perviy;

public class RadioStation {
    private String name;

    public RadioStation(String name){

        this.name=name;
    }

    public void broadcast(String message){
    System.out.println("["+name+"] Аноним: "+ message);
    }

    public void broadcast(String callsign, String message) {
    System.out.println("["+name+"] " + callsign+ ": " +message);
    }

    public void broadcast() {
        System.out.println("["+name+"] Ждём сигнала...");

    }
}

class RadioStationTest{
   public void main(String[]args) {
        RadioStation station = new RadioStation("Полночь");
        station.broadcast();
        station.broadcast("Кто-нибудь ещё слышит музыку на этой частоте?");
        station.broadcast("Сова", "Это я. Следующая передача начнётся в полночь.");

   }
}



/**
 * Задача «Тайная радиостанция»
 * Ты пишешь программу для ведущего ночного радио. Слушатель может выйти в эфир под своим позывным, передать анонимное сообщение или сделать анонс следующей передачи.
 * Создай класс RadioStation. У каждой станции есть поле String name. Имя станции задаётся через конструктор RadioStation(String name) и выводится в начале каждой реплики.
 * В классе напиши три перегруженных метода broadcast. Каждый выводит одну строку в консоль.
 * Вызов
 * Что делает станция:
 * broadcast() Объявляет, что ждёт сигнала
 * broadcast(String message) Зачитывает анонимное сообщение
 * broadcast(String callsign, String message) Зачитывает сообщение и называет позывной автора
 * Проверь свой класс в main:
 * RadioStation station = new RadioStation("Полночь");
 *
 * station.broadcast();
 * station.broadcast("Кто-нибудь ещё слышит музыку на этой частоте?");
 * station.broadcast("Сова", "Это я. Следующая передача начнётся в полночь.");
 * Ожидаемый вывод:
 * [Полночь] Ждём сигнала...
 * [Полночь] Аноним: Кто-нибудь ещё слышит музыку на этой частоте?
 * [Полночь] Сова: Это я. Следующая передача начнётся в полночь.
 * Бонус — перегрузка конструкторов. Добавь конструктор без параметров, чтобы new RadioStation() создавал станцию с именем "Неизвестная частота". Попробуй сделать это одной строкой через this(...).
 */
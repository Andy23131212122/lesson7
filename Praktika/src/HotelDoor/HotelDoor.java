package HotelDoor;

public class HotelDoor {

    int room;
    String guest;

    public HotelDoor(int room, String guest){
    this.room=room;
    this.guest=guest;
    }

    public void open(int room){

        if(this.room==room) {
            System.out.println("Дверь открыта");}
        else{System.out.println("Неверный номер");}
    }

    public void open(String guest){
        if(this.guest.equals(guest)){
            System.out.println("Дверь открыта");}
        else {System.out.println("Незнакомый гость");}
    }
}


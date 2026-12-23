package yrok3_4;

import java.sql.SQLOutput;

public class Practice2 {
    static void main(String[] args) {
        int money=100;
        while(money>0){
            System.out.println("Делайте ставку");
            System.out.println("Вы проиграли");
            money=money-10;
        }
    }
}

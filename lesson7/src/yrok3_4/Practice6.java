package yrok3_4;

public class Practice6 {
    static void main(String[] args) {
        int i=1;
        do{
            System.out.println(i); //вывод на экран только 1, т.к. i++ стоит после вывода на экран
            i++;// если i++ поставить до вывода на экран, то вывод на экране будет 2
        }
        while(i==10);
    }
}

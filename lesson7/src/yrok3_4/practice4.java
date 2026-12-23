package yrok3_4;

public class practice4 {
    static void main(String[] args) {
        int a=5;
        while(a>3){
            System.out.println(a);
        }

        int b=5;
        while (++b>10){ //b=5 сначала увеличиться на 1 -> 6>10 false
            b++; // ответ 6
        }

        int c=5; //c=5 сначала увеличится на 1 -> 6<10 true, потом опять увеличится на 1 (с++ в теле)
        while (++c<10){ //далее станет 7<10 true и опять с++ увеличит на 1 и остановится на 10<10 false
            c++;
        }
    }
}

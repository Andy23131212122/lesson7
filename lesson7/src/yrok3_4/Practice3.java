package yrok3_4;

public class Practice3 {
    static void main(String[] args) {
        boolean b=true;
        int a=1;
        while(b){
            System.out.println(a);
            if(a%3==0 && a%7==0){
                b=false;
            }
            a++;
        }

    }
}

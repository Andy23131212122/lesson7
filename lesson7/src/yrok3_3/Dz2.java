package yrok3_3;

public class Dz2 {


        static void hours(){
            OUTER:
            for (int h = 0; h < 6; h++) {
                MIDDLE:
                for (int m = 0; m < 60; m++) {
                    if(h>1 && m%10==0){
                        break OUTER;}
                    INNER:
                    for (int s = 0; s < 60; s++) {
                        if(s*h>m){
                            continue MIDDLE;}
                        System.out.println(h + ":" + m + ":" + s);
                    }
                }
            }
        }
public static void main(String[] args) {
        hours();
    }
}
package yrok3_3;

public class Dz {


        static void hours(){
            OUTER:
            for (int h = 0; h <= 5; h++) {
                MIDDLE:
                for (int m = 0; m < 60; m++) {
                    INNER:
                    for (int s = 0; s < 60; s++) {
                        System.out.println(h + ":" + m + ":" + s);
                    }
                }
            }
        }
public static void main(String[] args) {
        hours();
    }
}
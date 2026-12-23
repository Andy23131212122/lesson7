package massivi;

public class info_Massive {
    public static void main(String[]args){
        int [] arr={ //array
                10, 2, 8, 9, 10, 7
        };
    System.out.println(arr[0]); //  0 это порядковый номер (он же индекс в массиве №1
    System.out.println(arr.length); //показывает кол-во элементов внутри массива
    arr[5]=11; //так заменить значение под порядковым номером 5 (начиная с 0)(т.е. 7 на 11)
    System.out.println(arr[5]);
    for(int i=0; i<arr.length; i++){
        System.out.println(arr[i]);
    }
        System.out.println();


    int summ=0; // в цикле сумма всех элементов из массива
    for(int i=0; i<arr.length; i++){
        summ+=arr[i];
        }
        System.out.println(summ);
        System.out.println();

    int count=0;
        for(int i=0; i<arr.length; i++){
        count++;
    }
        System.out.println(count);
    }
}

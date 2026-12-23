package massivi;

public class practice1 {
    public static void main(String[] args) {
        int arr[] = {10, 2, 8, 9, 10, 7};
        System.out.println("показатель кол-ва переменных: " + arr.length);
        System.out.println();
        for (int i = 5; i >= 0; i--) {      //Задача 1. Вывести элементы в обратном порядке
            System.out.println(arr[i]);
        }

        System.out.println();
        int max = arr[0];      //Задача 2. Найти максимальный элемент
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {               // если текущий элемент больше текущего максимума
                max = arr[i];                 // обновляем максимум
            }
        }
        System.out.println("Максимальное значение: " + max);

        int min = arr[0]; //Задача 3. Найти минимальный элемент
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("минимальное значение: " + min);

        int summ = 0; //Задача 4. Посчитать сумму чётных элементов
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                summ = summ + arr[i];     //summ+=arr[i];
            }
        }System.out.println("сумма четных чисел: " + summ);

        int count=0;        //Задача 5. Посчитать количество элементов больше 5
        for(int i=0; i<arr.length; i++){
            if(arr[i]>5){
                count++;}
        }
        System.out.println("кол-во чисел > 5: " +count);


        double sum = 0;  //Задача 6. Среднее арифметическое
        for(int i=0; i<arr.length; i++){
            sum = sum + arr[i];     //sum+=arr[i];
        } double sArefm=sum/arr.length;

        System.out.println("Среднее арифметическое: " +sArefm);


        for(int i=0; i<arr.length; i++){ //Задача 7. Заменить все элементы на их удвоенное значение
        arr[i] = arr[i] * 2;  //или arr[i] *= 2;
        }System.out.print("Обновлённый массив: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        arr = new int[]{10, 2, 8, 9, 10, 7}; // массив пересоздал, так как эта задача идет после 7, а в 7 массив изменился (*2)
        int count1=0;        //Задача 8. Посчитать, сколько раз встречается число 10
        for(int i=0; i<arr.length; i++){
            if(arr[i]==10){
                count1++;}
        }
        System.out.println("число 10 в массиве: " +count1);
        System.out.println();


        int summ1=0; //Задача 9. Сумма элементов на чётных индексах
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2==0){
                summ1=summ1+arr[i];
            }
        }System.out.print("сумма четных чисел: ");
        for(int i=0; i<arr.length; i++){
        }System.out.print(summ1+ " " );
        System.out.println();


        System.out.println();
        System.out.print("числа больше 0: ");
        for(int j=0; j<arr.length; j++){ //Задача 10. Вывести только положительные элементы
          if(arr[j]>0){ System.out.print(arr[j]+" ");}
        }System.out.println();



        System.out.println();
        arr = new int[]{10, 2, 8, 15, 10, 7};
        int temp = arr[0];
        arr[0]=arr[arr.length-1];
        arr[arr.length-1]=temp;
        for(int j=0; j<arr.length; j++){ //Задача 11. Поменять местами первый и последний элемент
        System.out.print(arr[j]+" ");}
        System.out.println();


        int max1 = arr[0]; int maxIndex=0;
        for(int i=0; i<arr.length; i++){ //Задача 12. Найти индекс максимального элемента
            if(arr[i]>max1){
                max1=arr[i];
                maxIndex=i;
            }
        } System.out.println(" Максимальный индекс "+maxIndex);

        System.out.println();
        arr = new int[]{10, 2, 8, 9, 10, 7};
        int min1 = arr[0]; int minIndex=0;
        for(int i=0; i<arr.length; i++){
                if(arr[i]<min1){
                min1=arr[i];
                minIndex=i;
            }
            System.out.print(" ["+arr[i]+" ]");

        } System.out.println(" Минимальный индекс "+minIndex);
    }
    }



//решить еще с min!
//сгенерируй решение задачи, но условие не пиши, чтобы я научился читать код.
 //       (потом ей расписать решение)


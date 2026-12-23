package yrok3_4;

public class Practice1 {
    public static void main(String[]args){
        int i =1;
        while(i<=10){
            System.out.println(i);
            i++; //(i=i+1;) без i++ будут бесконечные 1111, так как каждый раз будет сравниваться 1<10
        }System.out.println(i);
}

}

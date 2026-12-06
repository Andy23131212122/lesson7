package yrok3_1;
import yrok2_8.Student; //там все, что нужно с модификатором public
/** package yrok2_8;
//reference data type

public class Student {
    public String name;
    public int course;
    public double grade;

    public Student(String name, int course, double grade) {
        this.name = name;
        this.course = course;
        this.grade = grade;
    }
    public static void swap(Student s1, Student s2){//когда в параметрах референс тип данных
        Student s3=s1;             //то подставляются только копии этих референсов
        s1=s2;                   //но существуют они только внутри метода
        s2=s3;
        System.out.println(s1.name+" это копия s1 внутри метода swap");
        System.out.println(s2.name+" это копия s2 внутри метода swap");
        System.out.println();
    }

    public static void changeName(Student s1){
        s1.name="Fedya"; //таким образом через копию референса можно менять оригинал)
    }
    public static void main(String[] args) {
        Student st1 = new Student("Vasya", 2, 9.5);
        Student st2 = new Student("Zaur", 1, 5.6);
        swap(st1,st2); //тут выводят оригиналы, а не копии
        System.out.println(st1.name+" это оригинал st1 main");
        System.out.println(st2.name+" это оригинал st2 main");
        System.out.println();
        changeName(st2);
        System.out.println(st2.name+" это оригинал st2 main измененный из метода changeName");


    }
} */
public class Dz_student_v2 {

    static void method1(Student s1, Student s2) {
// переделал с подсказкой ИИ, не полностью решила, дала подсказу
        if (s1.grade>s2.grade && s1.course>s2.course){
            System.out.println(s1.name + " имеет ср.арифм. оценку и курс обучения выше, чем "+ s2.name);
        } else if(s1.grade>s2.grade && s2.course>s1.course){
            System.out.println(s1.name + " имеет ср.арифм. оценку выше, чем "+ s2.name+" , но курсом ниже");}
        else if(s2.grade>s1.grade && s2.course>s1.course){
            System.out.println(s2.name + " имеет ср.арифм. оценку и курс обучения выше, чем "+ s1.name);}
        else{System.out.println(s2.name + " имеет ср.арифм. оценку выше, чем "+ s1.name+" , но курсом ниже");}


    }

    public static void main(String[] kdfkd){
        Student st1 = new Student("Vasya", 2, 9.5);
        Student st2 = new Student("Zaur", 1, 9.6);
        method1(st1,st2);
    }

}

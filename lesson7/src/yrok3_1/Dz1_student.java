package yrok3_1;
import yrok2_8.Student;

public class Dz1_student {

    static void method1(Student s1, Student s2) {
        if (s1.name.equals(s2.name) && s1.course == s2.course && s1.grade == s2.grade) {
            System.out.println("оба студента одинаковые ");
        }else {System.out.println("оба студента не одинаковые " );}
    }

    public static void main(String[] args){
        Student st1 = new Student("Vasya", 3, 9.4);
        Student st2 = new Student("Zaur", 3, 9.4);
        method1(st1,st2);
    }

}
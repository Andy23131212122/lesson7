package yrok3_1;
import yrok2_8.Student; //там все, что нужно с модификатором public


public class Dz_student_v3 {

    static void method1(Student s1, Student s2) {
// переделал с подсказкой ИИ, не полностью решила, дала подсказу
        if (s1.name.equals(s2.name) && s1.grade == s2.grade && s1.course == s2.course) {
           System.out.println("Данные студентов совпадают");
        } else {System.out.println("Данные студентов НЕ совпадают");}

    }

        public static void main (String[]kdfkd){
            Student st1 = new Student("Vasya", 2, 9.3);
            Student st2 = new Student("Zaur", 1, 8.5);
            method1(st1, st2); 
        }

}

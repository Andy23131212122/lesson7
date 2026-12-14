package yrok3_1;
import yrok2_8.Student; //там все, что нужно с модификатором public

public class Dz_student_v3 {

    static void method1(Student s1, Student s2) {
// переделал с подсказкой ИИ, не полностью решила, дала подсказу
        if (s1.name.equals(s2.name)) {
            if (s1.grade == s2.grade) {
                if (s1.course == s2.course) {
                    System.out.println("Курсы студентов совпадают");
                } else {
                    System.out.println("Курсы студентов НЕ совпадают");}

                System.out.println("Ср. арифм. оценки студентов совпадают");
            } else {
                System.out.println("оценки студентов НЕ совпадают");}
            System.out.println("Имена студентов совпадают");
        } else {System.out.println("Имена студентов НЕ совпадают");}

    }

        public static void main (String[]kdfkd){
            Student st1 = new Student("Vasya", 1, 9.5);
            Student st2 = new Student("Zaur", 1, 9.5);
            method1(st1, st2); 
        }
}

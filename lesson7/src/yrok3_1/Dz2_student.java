package yrok3_1;
import yrok2_8.Student; //там все, что нужно с модификатором public

public class Dz2_student {

    static void method1(Student s1, Student s2) {

        if (s1.name.equals(s2.name)) {

            if (s1.course == s2.course) {

                if (s1.grade == s2.grade) {
                    System.out.println("Имена, курсы и оценки студентов совпадают");
                } else { System.out.println("Имена и курсы студентов совпадают, но оценки разные");}

            } else {System.out.println("Имена студентов совпадают, но курсы и оценки разные");}

        } else {System.out.println("Имена студентов НЕ совпадают");}

    }

        public static void main (String[]args){
            Student st1 = new Student("Vasya", 1, 4.5);
            Student st2 = new Student("Vasya", 1, 9.5);
            method1(st1, st2); 
        }
}

package yrok3_1;
import yrok2_8.Student;

public class Dz2_student_equals {

    static void method1(Student s1, Student s2) {
        if (s1.name.equals(s2.name)) { //для сравнения поля name используем equals т.к. name String (а (s1.equals(s2) - неверно)

            if (s1.course == s2.course) {
                System.out.println("Оба студента учатся на одинаковом курсе " + s1.course + " и " + s2.course);
            } else {System.out.println("студенты не равны по курсу " +s1.course + " и " + s2.course);}

            if (s1.grade == s2.grade) {
                    System.out.println("у обоих студентов одинаковая ср. арифм. оценка " + s1.grade + " и " + s2.grade);
            } else {System.out.println("у студентов разные ср. арифм. оценки " +s1.grade + " и " + s2.grade);}

        }else {System.out.println("студенты не равны " +s1 + " и " + s2);}
    }

    public static void main(String[] args){
        Student st1 = new Student("Vasya", 3, 9.4);
        Student st2 = new Student("Zaur", 3, 9.4);
        method1(st1,st2);
    }

}
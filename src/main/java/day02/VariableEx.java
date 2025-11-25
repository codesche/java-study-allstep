package day02;

/**
 * 변수: 택배 박스는 크기가 다르듯, 컴퓨터도 데이터 종류에 따라 다른 상자가 필요하다.
 */

public class VariableEx {
    public static void main(String[] args) {
        int age = 25;
        double height = 175.5;
        boolean isStudent = false;
        char grade = 'A';
        String name = "홍길동";

        System.out.println("이름: " + name);
        System.out.println("나이: " + age);
        System.out.println("키: " + height);
        System.out.println("학생 여부: " + isStudent);
        System.out.println("등급: " + grade);
    }
}

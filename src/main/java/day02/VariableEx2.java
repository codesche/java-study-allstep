package day02;

/**
 * 정수끼리 나누면 소수점이 버려진다.
 * 10 / 3 = 3
 */

public class VariableEx2 {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        System.out.println(a + b);      // 13
        System.out.println(a - b);      // 7
        System.out.println(a * b);      // 30
        System.out.println(a / b);      // 3 (정수 나누기)
        System.out.println(a % b);      // 1
    }
}

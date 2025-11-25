package day02;

import java.util.Scanner;

/**
 * 사용자에게 두 숫자를 입력받고,
 * 더하기/빼기/곱하기/나누기 결과를 출력하는 프로그램 작성
 */
public class MiniCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 숫자: ");
        int a = sc.nextInt();

        System.out.print("두 번째 숫자: ");
        int b = sc.nextInt();

        System.out.println("합: " + (a + b));
        System.out.println("차: " + (a - b));
        System.out.println("곱: " + (a * b));
        System.out.println("나누기: " + (a / b));
        System.out.println("나머지: " + (a % b));
    }
}

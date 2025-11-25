package day02;

import java.util.Scanner;

/**
 * Scanner로 사용자 입력 받기
 * import는 "필요한 도구를 가져오는 것"
 */

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("숫자를 입력하세요: ");
        int number = sc.nextInt();

        System.out.println("입력한 숫자: " + number);
    }
}

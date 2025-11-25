# Java 강의 요약 (1강 & 2강)

1강과 2강 내용을 표와 함께 정리한 문서.

------------------------------------------------------------------------

## ✨ 1강 핵심 정리

### 배운 내용

-   프로그래밍이란?
-   Java 프로그램 구조
-   `System.out.println()` 사용법
-   변수의 개념

### 예시 코드

``` java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");

        int age = 20;
        String name = "홍길동";
        System.out.println("이름: " + name + ", 나이: " + age);
    }
}
```

------------------------------------------------------------------------

## ✨ 2강 핵심 정리

### ✔ 주요 개념

-   자료형(int, double, boolean, char, String)
-   산술 연산자(+, -, \*, /, %)
-   문자열 vs 숫자 구분
-   키보드 입력: Scanner

### ✔ 예시 코드

``` java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 숫자: ");
        int a = sc.nextInt();

        System.out.print("두 번째 숫자: ");
        int b = sc.nextInt();

        System.out.println("합: " + (a + b));
        System.out.println("곱: " + (a * b));
    }
}
```

------------------------------------------------------------------------

## 간단 요약

-   **1강:** "Java는 이렇게 실행됩니다!" 기본 구조 + 출력 + 변수
-   **2강:** "Java에서 자료는 이렇게 저장됩니다!" 자료형 + 연산 + 입력

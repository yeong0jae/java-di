package learn;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 클라이언트 역할인 메인 클래스에서 객체를 직접 생성하고 있는 상황
        final ExchangeRateProvider provider = new StandardInputExchangeRateProvider();
        final ExchangeRateRenderer renderer = new StandardOutputExchangeRateRenderer();
        renderer.setExchangeRateProvider(provider); // 메인 클래스에서 객체 관계 설정
        renderer.render();
    }
}

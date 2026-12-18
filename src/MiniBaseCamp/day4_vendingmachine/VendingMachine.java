package MiniBaseCamp.day4_vendingmachine;

import java.util.Map;
import java.util.Scanner;

public class VendingMachine {

    private Map<String, Integer> beverages = Map.of(
            "사이다", 1700,
            "콜라", 1900,
            "식혜", 2500,
            "솔의눈", 3000
    );

    static Scanner scanner = new Scanner(System.in);


    public void beverage() {    // 메뉴 출력
        for (Map.Entry<String, Integer> beverage : beverages.entrySet()) {
            System.out.println(beverage.getKey() + " " + beverage.getValue());
        }
    }

    public void order() {   // 음료 주문

        while (true) {
            System.out.println("구매할 음료를 입력하세요.");
            String userChoice = scanner.nextLine().trim();  // 공백제거

            if (!beverages.containsKey(userChoice)) {
                throw new IllegalArgumentException("정확한 메뉴명을 입력하세요.");
            }

            pay(userChoice, beverages.get(userChoice));     // pay로 이동
            break;
        }
    }

    public void pay(String beverage, Integer price) {       // 결제 메서드

        int coin = 0;
        while (coin < price) {
            System.out.println("현재 투입 금액: " + coin + "원 / 넣을 금액을 입력하세요.");
            String inputcoin = scanner.nextLine().trim();

            try {
                coin += InputValidator.validateCoin(inputcoin);
            } catch (IllegalArgumentException e) {
                System.out.println("돈이 부족합니다.");
            }
        }

        calculateChange(beverage, price, coin);     // 거스름돈 계산
    }

    private static Integer calculateChange(String beverage, Integer price, Integer coin) {  // 거스름돈 계산

        if (price > coin) {
            throw new IllegalArgumentException("돈이 부족합니다.");
        }

        System.out.println("구매 성공");
        int change = coin - price;
        System.out.println("잔액 : " + change + "원을 반환합니다.");
        return change;
    }
}
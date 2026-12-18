package MiniBaseCamp.day4_vendingmachine;

import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        VendingMachine vendingMachine = new VendingMachine();

        vendingMachine.beverage();  // 음료 출력

        vendingMachine.order(); // 음료 주문
    }
}

package MiniBaseCamp.day4_vendingmachine;

public class InputValidator {

    public static int validateCoin(String inputCoin) {

        try {
            int coin = Integer.parseInt(inputCoin.trim());

            if (coin <= 0) {
                throw new IllegalArgumentException("0보다 큰 액수를 입력하세요.");
            }
            return coin;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력해주세요.");
        }
    }
}

package MiniBaseCamp.day3_nicknamegenerator;

import java.util.List;
import java.util.Random;

public class Main {

    static void main(String[] args) {

        List<String> firstList = List.of("기절초풍", "멋있는", "재미있는");
        List<String> secondList = List.of("도전적인", "노란색의", "바보같은");
        List<String> thirdList = List.of("돌고래", "개발자", "오랑우탄");

        String first = generateNickname(firstList);
        String second = generateNickname(secondList);
        String third = generateNickname(thirdList);

        System.out.println(first + " " + second + " " + third);

    }

    private static String generateNickname(List<String> list) {

        Random random = new Random();
        int randomIndex = random.nextInt(list.size());

        return list.get(randomIndex);
    }
}

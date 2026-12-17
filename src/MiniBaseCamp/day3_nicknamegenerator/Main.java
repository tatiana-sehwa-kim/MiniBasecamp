package MiniBaseCamp.day3_nicknamegenerator;

import java.util.List;
import java.util.Random;

public class Main {

    static void main(String[] args) {

        List<String> firstList = List.of("기절초풍", "멋있는", "재미있는");
        List<String> secondList = List.of("도전적인", "노란색의", "바보같은");
        List<String> thirdList = List.of("돌고래", "개발자", "오랑우탄");

        System.out.println(pickRandom(firstList) + pickRandom(secondList) + pickRandom(thirdList));
    }

    private static String pickRandom(List<String> list) {
        return list.get(new Random().nextInt(list.size()));
    }
}
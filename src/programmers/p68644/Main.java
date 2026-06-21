package programmers.p68644;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        int[] numbers = {2, 1, 3, 4, 1};
        int[] solution = solution(numbers);
        for (int i : solution) {
            System.out.println("i = " + i);
        }
    }

    static public int[] solution(int[] numbers) {
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                list.add(numbers[i] + numbers[j]);
            }
        }

        int[] result = list.stream()
                .distinct()
                .sorted()
                .mapToInt(Integer::intValue)
                .toArray();

        return result;
    }
}

package p1157;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        String upperStr = str.toUpperCase();
        List<Character> characterList = new ArrayList<>();
        for (int i = 0; i < str.length(); i++) {
            characterList.add(upperStr.charAt(i));
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < characterList.size(); i++) {
            map.put(characterList.get(i), map.getOrDefault(characterList.get(i), 0) + 1);
        }

        Integer maxValue = Collections.max(map.values());
        List<Character> result = new ArrayList<>();

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue().equals(maxValue)) {
                result.add(entry.getKey());
            }
        }

        if (result.size() > 1) {
            System.out.println("?");
        } else {
            System.out.println(result.get(0));
        }
    }
}

package p10988;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        List<Character> charList = new ArrayList<>();
        for (int i = 0; i < str.length(); i++) {
            charList.add(str.charAt(i));
        }

        List<Character> copyList = new ArrayList<>();
        for (int i = charList.size(); i > 0; i--) {
            copyList.add(charList.get(i - 1));
        }

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < copyList.size(); i++) {
            sb.append(copyList.get(i));
        }

        if (str.contentEquals(sb)) {
            System.out.println("1");
        } else {
            System.out.println("0");
        }
    }
}

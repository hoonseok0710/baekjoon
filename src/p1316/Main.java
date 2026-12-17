package p1316;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        List<String> stringList = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            stringList.add(br.readLine());
        }

        int count = 0;
        for (int i = 0; i < stringList.size(); i++) {
            Set<Character> set = new HashSet<>();
            String str = stringList.get(i);

            if (str.length() == 1) {
                count++;
                continue;
            }

            while (true) {
                boolean next = false;
                // 문자열의 첫 번째 문자 반환
                char c = str.charAt(0);

                // Set에 문자열 존재 유무 확인
                if (set.contains(c)) {
                    break;
                } else {
                    // Set에 문자 추가
                    set.add(c);

                    // 추출한 첫 번째 같은 문자열로 시작하는문자열과 지 확인
                    while (!next) { // next가 false인 동안 반복문을 실행
                        if (str.startsWith(String.valueOf(c))) {
                            str = str.substring(1);
                        } else {
                            next = true;
                        }
                    }
                }

                if (str.isEmpty()) {
                    count++;
                    break;
                }
            }
        }

        System.out.println(count);
    }
}

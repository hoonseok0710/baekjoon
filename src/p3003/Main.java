package p3003;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int[] arr = {1, 1, 2, 2, 2, 8};
    static int[] result = new int[6];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < arr.length; i++) {
            result[i] = compare(arr[i], Integer.parseInt(st.nextToken()));
        }

        for (int i : result) {
            System.out.print(i + " ");
        }
    }

    static int compare(int i, int k) {
        int j = 0;
        while (true) {
            if (i == k) break;

            if (i > k) {
                j++;
                k++;
            } else {
                j--;
                k--;
            }
        }
        return j;
    }
}
package week04;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();

        int[][] items = new int[N][2];

        for (int i = 0; i < N; i++) {
            items[i][0] = sc.nextInt();
            items[i][1] = sc.nextInt();
        }

        int[] dp = new int[K + 1];

        for (int[] item : items) {
            int w = item[0];
            int score = item[1];

            if (w > K)
                continue;

            for (int i = K; i >= w; i--) {
                dp[i] = Math.max(dp[i], dp[i - w] + score);
            }
        }

        int max = 0;
        for (int i = 0; i <= K; i++) {
            max = Math.max(max, dp[i]);
        }

        System.out.println(max);
    }

}

// https://school.programmers.co.kr/learn/courses/30/lessons/389480
// [프로그래머스] 완전범죄 : Java
import java.util.*;

class Solution {
    public int solution(int[][] info, int n, int m) {
        // A도둑이 남긴 흔적의 누적 개수의 최솟값
        // 모든 물건을 훔쳐야 한다 -> 각 물건을 A 또는 B에게 할당하면서 n,m 조건 확인
        // 최악의 경우 2^40 -> 완탐은 불가, DP활용?
        // dp[i][a] = i 번째 물건을 처리했을 때, A의 누적 흔적이 a인 경우 B의 누적 흔적 최소값

        int len = info.length;

        int[][] dp = new int[len + 1][n];

        for (int i = 0; i <= len; i++) {
            Arrays.fill(dp[i], m);
        }

        dp[0][0] = 0;

        for (int i = 0; i < len; i++) {
            int da = info[i][0];
            int db = info[i][1];

            for (int a = 0; a < n; a++) {
                int b = dp[i][a];

                if (b == m) {
                    continue;
                }

                // A가 물건을 훔치는 경우
                if (a + da < n) {
                    dp[i + 1][a + da] = Math.min(dp[i + 1][a + da], b);
                }

                // B가 물건을 훔치는 경우
                if (b + db < m) {
                    dp[i + 1][a] = Math.min(dp[i + 1][a], b + db);
                }
            }
        }

        // A의 누적 흔적 최솟값 탐색
        for (int a = 0; a < n; a++) {
            if (dp[len][a] < m) {
                return a;
            }
        }

        return -1;
    }
}


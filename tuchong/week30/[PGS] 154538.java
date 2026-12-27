// https://school.programmers.co.kr/learn/courses/30/lessons/154538
// [프로그래머스] 숫자 변환하기 : Java
import java.util.*;

class Solution {
    public int solution(int x, int y, int n) {
        // 숫자를 만들기 위한 최소 연산 횟수 트래킹 (DP)
        // dp[i] = min(dp[i / 2], dp[i / 3], dp[i - n]) + 1

        int[] dp = new int[y + 1];
        dp[x] = 1;

        for (int i = x + 1; i <= y; i++) {
            int minVal = y + 1;

            if (i % 2 == 0 && dp[i / 2] != 0) {
                minVal = Math.min(minVal, dp[i / 2]);
            }

            if (i % 3 == 0 && dp[i / 3] != 0) {
                minVal = Math.min(minVal, dp[i / 3]);
            }

            if (i - n >= x && dp[i - n] != 0) {
                minVal = Math.min(minVal, dp[i - n]);
            }

            if (minVal != y + 1) {
                dp[i] = minVal + 1;
            }
        }

        return dp[y] - 1;
    }
}
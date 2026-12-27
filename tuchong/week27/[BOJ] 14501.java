// https://acmicpc.net/problem/14501
// [백준] 퇴사 : Java
import java.util.*;
import java.io.*;

public class Main {
    private static int[][] tps;
    private static int maxProfit;
    private static int N;

    public static void main(String[] args) {
        // 그리디는 불가 -> DP?
        // 생각이 나지 않음 -> 문제 조건상 완탐 가능
        // N+1 일에 퇴사

        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();

        tps = new int[N][2];

        for (int i = 0; i < N; i++) {
            tps[i][0] = sc.nextInt();
            tps[i][1] = sc.nextInt();
        }

        dfs(0, 0, 0);

        System.out.println(maxProfit);
    }

    private static void dfs(int curNode, int curProfit, int wait) {
        if (curNode == N) {
            maxProfit = Math.max(maxProfit, curProfit);
            return;
        }

        // 현재 날짜 선택X
        dfs(curNode + 1, curProfit, wait - 1);

        // 현재 날짜 선택O
        if (wait <= 0 && curNode + tps[curNode][0] <= N) {
            dfs(curNode + 1, curProfit + tps[curNode][1], tps[curNode][0] - 1);
        }
    }
}

// https://school.programmers.co.kr/learn/courses/30/lessons/131130
// [프로그래머스] 혼자 놀기의 달인 : Java
import java.util.*;

class Solution {
    private List<List<Integer>> adj_list;
    private boolean[] visited;

    public int solution(int[] cards) {
        int n = cards.length;
        adj_list = new ArrayList<>(n + 1);
        visited = new boolean[n + 1];

        for (int i = 0; i <= n; i++) {
            adj_list.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            adj_list.get(i + 1).add(cards[i]);
        }

        // 컴포넌트들 안의 노드 개수 저장하기
        List<Integer> counts = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                counts.add(dfs(i));
            }
        }

        if (counts.size() <= 1) {
            return 0;
        }

        Collections.sort(counts, Collections.reverseOrder());
        return counts.get(0) * counts.get(1);
    }

    private int dfs(int curNode) {
        visited[curNode] = true;
        int nodeCnt = 1;

        for (int nextNode: adj_list.get(curNode)) {
            if (!visited[nextNode]) {
                nodeCnt += dfs(nextNode);
            }
        }

        return nodeCnt;
    }
}
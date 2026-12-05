// https://school.programmers.co.kr/learn/courses/30/lessons/12978
// [프로그래머스] 배달 : Java
import java.util.*;

class Solution {
    public int solution(int N, int[][] road, int K) {
        // 시작점 존재, 양수 간선, 각 노드로 가는 최단 거리 구하기 -> 다익스트라

        // 1. 인접 리스트 만들기
        List<List<int[]>> adj_list = new ArrayList<>();

        for (int i = 0; i <= N; i++) {
            adj_list.add(new ArrayList<>());
        }

        for (int[] edge: road) {
            adj_list.get(edge[0]).add(new int[]{edge[1], edge[2]});
            adj_list.get(edge[1]).add(new int[]{edge[0], edge[2]});
        }

        // 2. 다익스트라
        int[] costs = new int[N+1];
        Arrays.fill(costs, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        costs[1] = 0;
        pq.offer(new int[] {1, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();

            if (costs[cur[0]] < cur[1]) continue;

            for (int[] next: adj_list.get(cur[0])) {
                int newD = costs[cur[0]] + next[1];
                if (newD < costs[next[0]]) {
                    costs[next[0]] = newD;
                    pq.offer(new int[] {next[0], newD});
                }
            }
        }

        // 3. 배달 가능 마을 개수 구하기
        int answer = 0;
        for (int i = 1; i < costs.length; i++) {
            if (costs[i] <= K) answer++;
        }

        return answer;
    }
}
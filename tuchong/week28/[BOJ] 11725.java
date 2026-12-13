// https://acmicpc.net/problem/11725
// [백준] 트리의 부모 찾기 : Java
import java.util.*;
import java.io.*;

public class Main {
    private static int[] answer;
    private static boolean[] visited;
    private static List<List<Integer>> adj_list;

    public static void main(String[] args) throws IOException {
        // 인접리스트를 만들고, 1번 노드부터 시작해서 dfs로 하위 노드 탐색하면서 부모 노드를 저장

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        answer = new int[N + 1];
        visited = new boolean[N + 1];
        adj_list = new ArrayList<>(N + 1);

        for (int i = 0; i <= N; i++) {
            adj_list.add(new ArrayList<>());
        }

        for (int i = 0; i < N - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int node1 = Integer.parseInt(st.nextToken());
            int node2 = Integer.parseInt(st.nextToken());
            adj_list.get(node1).add(node2);
            adj_list.get(node2).add(node1);
        }

        dfs(1);

        for (int i = 2; i <= N; i++) {
            System.out.println(answer[i]);
        }
    }

    private static void dfs(int curNode) {
        visited[curNode] = true;

        for (int nextNode: adj_list.get(curNode)) {
            if (!visited[nextNode]) {
                answer[nextNode] = curNode;
                dfs(nextNode);
            }
        }
    }
}
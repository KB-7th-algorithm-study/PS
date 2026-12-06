import java.util.*;

class Node {
    int edge;
    int cost;

    public Node(int edge, int cost){
        this.edge = edge;
        this.cost = cost;
    }
}

class Solution {

    public int[] dijkstra(boolean[] visited,
        List<List<Node>> graph, int[] dist,
        PriorityQueue<Node> pq) {

        //출발지
        visited[1] = true;
        dist[1] = 0;
        pq.add(new Node(1, 0));

        while(!pq.isEmpty()){

            Node cur = pq.poll();

            if (cur.cost > dist[cur.edge]) continue;

            for (Node next : graph.get(cur.edge)){
                int newCost = dist[cur.edge] + next.cost;
                if (newCost < dist[next.edge]){
                    dist[next.edge] = newCost;
                    pq.add(new Node(next.edge, dist[cur.edge] + next.cost));
                }

            }

        }

        return dist;
    }

    public int solution(int N, int[][] road, int K) {

        List<List<Node>> graph = new ArrayList<>();
        for (int i = 0; i <= N; i++){
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < road.length; i++){
            graph.get(road[i][0]).add(new Node(road[i][1], road[i][2]));
            graph.get(road[i][1]).add(new Node(road[i][0], road[i][2]));
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((o1, o2)
            -> {
            //비용이 적은 노드가 먼저 나오게
            if (o1.cost != o2.cost){
                return Integer.compare(o1.cost, o2.cost);
            }

            return Integer.compare(o1.edge, o2.edge);
        }
        );

        boolean[] visited = new boolean[N + 1];
        int[] dist = new int[N + 1];

        for (int i = 1; i <= N; i++){
            dist[i] = Integer.MAX_VALUE;
        }

        dist = dijkstra(visited, graph, dist, pq);

        int result = 0;
        for (int i = 1; i <= N; i++){
            if (dist[i] <= K) result++;
        }

        return result;
    }
}

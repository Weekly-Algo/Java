import java.io.*;
import java.util.*;

// https://www.acmicpc.net/problem/1753
public class BOJ_G4_1753_최단경로 {
    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        // 풀이
        int[] input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int V = input[0];
        int E = input[1];
        int start = Integer.parseInt(br.readLine());
        // V + 1 개의 리스트를 원소로 갖는 배열
        List<Edge>[] adj = new ArrayList[V + 1];
        for (int i = 0; i <= V; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < E; i++) {
            input = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int u = input[0];
            int v = input[1];
            int w = input[2];
            adj[u].add(new Edge(v, w));
        }

        int[] dist = new int[V+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;
        Queue<Node> q = new PriorityQueue<Node>();
        q.offer(new Node(start, 0));
        while (!q.isEmpty()){
            Node curr = q.poll();
            if (curr.distance > dist[curr.u])
                continue;
            List<Edge> edges = adj[curr.u];
            for (Edge edge : edges) {
                // 현재 정점까지의 거리 + 다음 간선까지의 거리 < 현재 설정되어 있는 거리
                // 이 경우 거리를 업데이트
                if (curr.distance + edge.w  < dist[edge.v]) {
                    dist[edge.v] = curr.distance + edge.w;
                    // 간선 정보에 따라 이동한 후 이를 큐에 삽입
                    q.offer(new Node(edge.v, dist[edge.v]));
                }
            }
        }
        for (int i = 1; i < dist.length; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                sb.append("INF\n");
            else
                sb.append(dist[i]).append("\n");
        }
        System.out.println(sb);
    }

    static class Edge {
        int v;
        int w;

        Edge(int v, int w){
            this.v = v;
            this.w = w;
        }
    }

    static class Node implements Comparable<Node> {
        int u;
        int distance;

        Node(int u, int distance){
            this.u = u;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node o1) {
            return this.distance - o1.distance;
        }
    }

    public static void main(String[] args) throws IOException {
        solution();
    }
}

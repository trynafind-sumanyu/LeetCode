class Solution {
    public boolean[] findAnswer(int n, int[][] edges) {

        int E = edges.length;

        List<int[]>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj[u].add(new int[]{v, w});
            adj[v].add(new int[]{u, w});
        }

        long[] from_src = dijkstra(adj, 0);
        long[] from_dest = dijkstra(adj, n - 1);

        boolean[] res = new boolean[E];
        long minDist = from_src[n - 1];
        if (minDist == Long.MAX_VALUE) {
            return res;
        }

        for (int i = 0; i < E; i++) {

            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            /*    we will check src....x(a)...(b)y...dest
                                    x   +   w  +   y

              if x+y+w == min dist form src -> dest return true
              for some cases we may get x > dist_src_to_y hence
              check both cases src...x(a)...(b)y....dest || src...y(b)...(a)x...dest
              if get any one true we will mark it true

             */

            //Case 1 : src...a...b...dest
            long dist_from_src = from_src[u];    // x
            long dist_form_dest = from_dest[v];  // y

            if (dist_from_src != Long.MAX_VALUE && dist_form_dest != Long.MAX_VALUE
                    && dist_from_src + w + dist_form_dest == minDist) {
                res[i] = true;
            }

            //Case 2 : src...b...a...dest
            dist_from_src = from_src[v];    // x
            dist_form_dest = from_dest[u];  // y

            if (dist_from_src != Long.MAX_VALUE && dist_form_dest != Long.MAX_VALUE
                    && dist_from_src + w + dist_form_dest == minDist) {
                res[i] = true;
            }
        }

        return res;


    }

    private long[] dijkstra(List<int[]>[] adj, int src) {

        int n = adj.length;
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[src] = 0;

        //Priority Queue stores {node -> curr_dist} sorted by distance in ascending order
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.offer(new long[]{src, 0});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();

            int u = (int) curr[0];
            long d = curr[1];

            if(d > dist[u]){
                continue;
            }

            for(int[] edge : adj[u]){
                int v = edge[0];
                int w = edge[1];
                if(dist[u] + w < dist[v]){
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{v, dist[v]});
                }
            }
        }
        return dist;
    }
}
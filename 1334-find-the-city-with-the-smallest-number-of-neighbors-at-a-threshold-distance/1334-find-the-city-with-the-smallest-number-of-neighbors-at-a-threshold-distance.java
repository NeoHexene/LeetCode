class Solution {

    private int dijkstras(List<List<int[]>> adj, int distanceThreshold, int n, int src) {

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);    
        });

        dist[src] = 0;
        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            int currnode = curr[1];
            int currdist = curr[0];

            if (dist[currnode] < currdist) {
                continue;
            }

            for (int[] node : adj.get(currnode)) {

                int nodeval = node[0];
                int nodedist = node[1];

                if (nodedist + currdist < dist[nodeval]) {
                    dist[nodeval] = nodedist + currdist;
                    pq.offer(new int[]{dist[nodeval], nodeval});
                }
            }
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (dist[i] <= distanceThreshold) {
                count++;
            }
        }

        return count;
    }

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {

        // Dijkstras Algorithm

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
            adj.get(edge[1]).add(new int[]{edge[0], edge[2]});
        }

        int countmax = n;
        int cityNo = -1;

        for (int city = 0; city < n; city++) {

            int count = dijkstras(adj, distanceThreshold, n, city);

            if (count <= countmax) {
                countmax = count;
                cityNo = city;
            }
        }

        return cityNo;

        /*

        TC: O(N * ((N + E) log N))
        SC: O(N + E)
        
        */

        /*

        Floyd Warshall Algorithm:

        int[][] dist = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
            dist[i][i] = 0;
        }

        for (int[] edge : edges) {
            dist[edge[0]][edge[1]] = edge[2];
            dist[edge[1]][edge[0]] = edge[2];
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] != Integer.MAX_VALUE && dist[k][j] != Integer.MAX_VALUE) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        int countMax = n;
        int cityNo = -1;

        for (int city = 0; city < n; city++) {

            int count = 0;

            for (int adjCity = 0; adjCity < n; adjCity++) {
                if (dist[city][adjCity] <= distanceThreshold) {
                    count++;
                }
            }

            if (count <= countMax) {
                countMax = count;
                cityNo = city;
            }
        }

        return cityNo;

        TC: O(N^3)
        SC: O(N^2)

        */
    }
}
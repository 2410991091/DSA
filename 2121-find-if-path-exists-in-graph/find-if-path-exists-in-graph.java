class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        //adjency list banana sabse peheele

        List<List<Integer>> adj =new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

    for(int i = 0; i < edges.length; i++) {

    int u = edges[i][0];
    int v = edges[i][1];

    adj.get(u).add(v);
    adj.get(v).add(u);
}

          boolean[] visited = new boolean[n];

        // Step 4: Queue
        Queue<Integer> q = new LinkedList<>();

        q.add(source);
        visited[source] = true;

        // Step 5: BFS
        while(!q.isEmpty()) {

            int curr = q.poll();

            // Destination found
            if(curr == destination) {
                return true;
            }

            // Visit neighbours
            for(int neighbour : adj.get(curr)) {

                if(!visited[neighbour]) {

                    visited[neighbour] = true;
                    q.add(neighbour);
                }
            }
        }

        return false;
        
    }
}
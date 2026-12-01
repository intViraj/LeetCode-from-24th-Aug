
class Solution {
    class Node {
        int dest;
        int wt;

        Node(int dest, int wt) {
            this.dest = dest;
            this.wt = wt;
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<Node>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] i : flights) {
            int u = i[0];
            int v = i[1];
            int wt = i[2];
            graph.get(u).add(new Node(v, wt));
        }

        Queue<Node> q = new LinkedList<>();
        int[] mini = new int[n];
        Arrays.fill(mini, Integer.MAX_VALUE);

        mini[src] = 0;
        q.add(new Node(src, 0));

        int steps = 0;

        while (!q.isEmpty() && steps <= k) {
            int size = q.size();
            int[] nextMini = mini.clone();

            for (int i = 0; i < size; i++) {
                Node curr = q.poll();
                int u = curr.dest;
                int curr_wt = curr.wt;

                for (Node V : graph.get(u)) {
                    int newCost = curr_wt + V.wt;

                    if (nextMini[V.dest] > newCost) {
                        nextMini[V.dest] = newCost;
                        q.add(new Node(V.dest, newCost));
                    }
                }
            }

            mini = nextMini;
            steps++;
        }

        return mini[dst] == Integer.MAX_VALUE ? -1 : mini[dst];
    }
}

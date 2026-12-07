class Solution {
    int[] parent;
    int[] size;
    public int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }
    public void union(int u, int v) {
        int pu = find(u);
        int pv = find(v);
        if (pu == pv) return;
        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Connect accounts using common emails
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);
                if (map.containsKey(email)) {
                    union(i, map.get(email));
                } else {
                    map.put(email, i);
                }
            }
        }

        // Step 2: Group emails by ultimate parent
        HashMap<Integer, TreeSet<String>> merged = new HashMap<>();

        for (String email : map.keySet()) {
            int root = find(map.get(email));
            merged.putIfAbsent(root, new TreeSet<>());
            merged.get(root).add(email);
        }

        // Step 3: Build final answer
        List<List<String>> result = new ArrayList<>();

        for (int root : merged.keySet()) {
            List<String> list = new ArrayList<>();
            list.add(accounts.get(root).get(0));
            list.addAll(merged.get(root));
            result.add(list);
        }

        return result;
    }
}

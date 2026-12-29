class Solution {
    int time=0;
    List<List<Integer>> result=new ArrayList<>();

    public void dfs(ArrayList<ArrayList<Integer>> graph,int parent,int src,boolean[]visited,int[]dt ,int []low,boolean [] ap){
        visited[src]=true;
        dt[src]=low[src]=++time;
        int childern=0;
        for(int v : graph.get(src)){
            if(v==parent)continue;
            else if(visited[v]){
                low[src]=Math.min(low[src],dt[v]);
            }else{
                dfs(graph,src,v,visited,dt,low,ap);
                low[src]=Math.min(low[src],low[v]);
                if(dt[src]<low[v]){
                    List<Integer> bridge=new ArrayList<>();
                    bridge.add(src);
                    bridge.add(v);
                    result.add(bridge);
                }
            }
        }
        // return result;
    }
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int [] dt=new int [n];
        int [] low=new int [n];
        boolean [] visited=new boolean [n];
        boolean [] ap=new boolean [n];

        ArrayList<ArrayList<Integer>> graph=new ArrayList<>();

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<connections.size();i++){
            int u=connections.get(i).get(0);
            int v=connections.get(i).get(1);

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(graph,-1,i,visited,dt,low,ap);
            }
        }
        return result;
    }
}
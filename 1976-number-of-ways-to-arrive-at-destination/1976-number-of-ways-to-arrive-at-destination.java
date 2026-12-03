class Solution {
    class Node{
        int dest;
        long time;
        Node(int dest,long time){
            this.dest=dest;
            this.time=time;
        }
    }
    public void diji(ArrayList<ArrayList<Node>> graph,int src,TreeSet<Node> set,long [] result,int [] c_ways){
        int MOD = 1000000007;
        result[src]=0;
        set.add(new Node(src,0));
        c_ways[src]=1;

        while(!set.isEmpty()){
            Node curr=set.pollFirst();

            int u=curr.dest;
            long u_Time=curr.time;

            for(Node V : graph.get(u)){
                int v=V.dest;
                long v_time=V.time;
                if(result[v]>u_Time+v_time){
                    set.remove(new Node(v,result[v]));
                    result[v]=u_Time+v_time;
                    c_ways[v] = c_ways[u];
                    set.add(new Node(v,result[v]));
                }else if(result[v]==u_Time + v_time){
                    c_ways[v]=(c_ways[v]+c_ways[u])%MOD;
                }
            }
        }
    }
    public int countPaths(int n, int[][] roads) {
        long [] result=new long [n];
        int [] c_ways=new int [n];
        Arrays.fill(result,Long.MAX_VALUE);

        ArrayList<ArrayList<Node>> graph=new ArrayList<>();
        TreeSet<Node> set=new TreeSet<>((a,b) -> {
            if(a.time==b.time){
                return Long.compare(a.dest,b.dest);
            }else{
                return Long.compare(a.time,b.time);
            }
        });
        
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int []i : roads){
            int u=i[0];
            int v=i[1];
            long time=(long)i[2];

            graph.get(u).add(new Node(v,time));
            graph.get(v).add(new Node(u,time));
        }
        diji(graph,0,set,result,c_ways);
        return c_ways[n-1];     
    }
}
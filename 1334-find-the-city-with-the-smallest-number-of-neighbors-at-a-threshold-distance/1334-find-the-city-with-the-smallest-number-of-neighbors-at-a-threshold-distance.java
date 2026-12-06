class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int [][] graph=new int [n][n];
        for(int i=0;i<n;i++){

            Arrays.fill(graph[i],Integer.MAX_VALUE);
        }
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<n;j++){
        //         if(i==j){
        //             graph[i][j]=0;
        //         }
        //     }
        // }

        for(int [] i : edges){
            int u=i[0];
            int v=i[1];
            int wt=i[2];

            graph[u][v]=wt;
            graph[v][u]=wt;
        }

        for(int i=0;i<n;i++){
            
            for(int u=0;u<n;u++){
                for(int v=0;v<n;v++){
                    if(graph[u][i]!=Integer.MAX_VALUE && graph[i][v]!=Integer.MAX_VALUE && graph[u][i]+graph[i][v] < graph[u][v]){
                        graph[u][v]=graph[u][i]+graph[i][v];
                    }
                }
            }
        }
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int cnt=0;
            for(int j=0;j<n;j++){
                if(i==j){
                    graph[i][j]=0;
                    continue;
                }
                if(graph[i][j]<=distanceThreshold){
                    cnt++;
                }
            }
            if(min>=cnt){
                min=cnt;
                max=Math.max(i,max);
            }
        }
        return max;
    }
}
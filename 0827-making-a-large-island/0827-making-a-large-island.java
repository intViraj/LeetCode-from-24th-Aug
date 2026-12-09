class Solution {
    int [][] directions=new int [][]{{0,1},{1,0},{-1,0},{0,-1}};

    public void DFS(int n,int []src ,boolean [][] visited ,int [][] grid,int id,HashMap<Integer,Integer> map){
        visited[src[0]][src[1]]=true;
        grid[src[0]][src[1]]=id;
        map.put(id,map.getOrDefault(id,0)+1);

        for(int [] dir : directions){
            int x=src[0]+dir[0];
            int y=src[1]+dir[1];
            if(x<0 || y<0 || x>=n || y>=n|| visited[x][y] || grid[x][y]==0)continue;
            DFS(n,new int []{x,y},visited,grid,id,map);
        }
        return;
    }
    public int largestIsland(int[][] grid) {
        int n=grid.length;
        int id=2;
        HashMap<Integer,Integer> map=new HashMap<>();
        boolean [][]visited=new boolean[n][n];
        int max=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(visited[i][j] || grid[i][j]==0)continue;
                DFS(n,new int []{i,j},visited,grid,id,map);
                max=Math.max(max,map.get(id));
                id++;
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    int currsize=1;
                    HashSet<Integer> set=new HashSet<>();
                    for(int [] dir : directions){
                        int x=i+dir[0];
                        int y=j+dir[1];

                        if(x<0 || y<0 || x>=n || y>=n || grid[x][y]==0 || set.contains(grid[x][y]))continue;

                        currsize+=map.get(grid[x][y]);
                        set.add(grid[x][y]);
                    }
                    max=Math.max(currsize,max);
                }
            }
        }
        return max;
    }
}
//do it with binary search as well
class Solution {
    int [][] directions=new int [][]{{0,1},{1,0},{0,-1},{-1,0}};
    public int swimInWater(int[][] grid) {
        int n=grid.length;
        //dijikstra
        TreeSet<int []> set=new TreeSet<>(((a, b) -> {
            if (a[2] != b[2])
                return Integer.compare(a[2], b[2]);

            if (a[0] != b[0])
                return Integer.compare(a[0], b[0]);

            return Integer.compare(a[1], b[1]);
        }));
        boolean [][] visited=new boolean[n][n];
        int [][] result=new int [n][n];
        for(int i=0;i<n;i++)Arrays.fill(result[i],Integer.MAX_VALUE);  
        // visited[0][0]=true;
        result[0][0]=grid[0][0];
        set.add(new int[]{0,0,result[0][0]});

        int max=Integer.MIN_VALUE;

        while(!set.isEmpty()){
            int [] curr=set.pollFirst();
            int r=curr[0];
            int c=curr[1];
            int currwt=curr[2];
            if (visited[r][c]) continue;
            visited[r][c] = true;
            if (r == n - 1 && c == n - 1) {
                return currwt;
            }
            for(int [] dir : directions){
                int x=curr[0]+dir[0];
                int y=curr[1]+dir[1];
                if(x<0 || y<0 || x>=n || y>=n || visited[x][y])continue;
                int newwt = Math.max(currwt, grid[x][y]);
                if(result[x][y]>newwt){
                    // set.remove(new int []{x,y,result[x][y]});
                    result[x][y]=newwt;
                    set.add(new int []{x,y,result[x][y]});
                }
            }
        }
        return -1;

    }
}
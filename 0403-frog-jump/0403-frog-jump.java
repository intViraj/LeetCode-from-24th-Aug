class Solution {
    Boolean[][] dp;
    public boolean solve(int[] stones, int i, int jump, int n) {
        if (i == n - 1) return true;
        if (dp[i][jump] != null) {
            return dp[i][jump];
        }
        for (int nextJump = jump - 1; nextJump <= jump + 1; nextJump++) {
            if (nextJump <= 0) continue;
            int nextPosition = stones[i] + nextJump;
            int nextIndex = Arrays.binarySearch(
                stones, i + 1, n, nextPosition
            );
            if (nextIndex >= 0) {
                if (solve(stones, nextIndex, nextJump, n)) {
                    return dp[i][jump] = true;
                }
            }
        }
        return dp[i][jump] = false;
    }

    public boolean canCross(int[] stones) {
        int n = stones.length;
        if (n == 1) return true;
        if (stones[1] != 1) return false;
        dp = new Boolean[n][n + 1];
        return solve(stones, 1, 1, n);
    }
}

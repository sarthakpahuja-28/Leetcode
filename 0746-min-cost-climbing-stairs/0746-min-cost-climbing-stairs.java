class Solution {
    public int costs(int [] cost,int idx,int [] dp){
        if(idx == 0 || idx ==1 ) return cost[idx];
        if(dp[idx]!=-1)return dp[idx];
        return dp[idx]=cost[idx]+Math.min(costs(cost,idx-1,dp),costs(cost,idx-2,dp));
    }
    public int minCostClimbingStairs(int[] cost) {
        int [] d=new int [cost.length];
        Arrays.fill(d,-1);
        return Math.min(costs(cost,cost.length-1,d),costs(cost,cost.length-2,d));
    }
}
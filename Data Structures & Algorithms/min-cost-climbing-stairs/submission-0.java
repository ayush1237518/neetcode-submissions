class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int twoStepsAhead = 0;
        int oneStepAhead = 0;

        for (int i = cost.length - 1; i >= 0; i--) {
            int currentCost = cost[i] + Math.min(oneStepAhead, twoStepsAhead);
            twoStepsAhead = oneStepAhead;
            oneStepAhead = currentCost;
        }
        return Math.min(oneStepAhead, twoStepsAhead);
    }
}
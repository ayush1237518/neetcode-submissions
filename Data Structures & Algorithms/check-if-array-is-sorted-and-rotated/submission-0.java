class Solution {
    public boolean check(int[] nums) {
        int drops = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int next = nums[(i + 1) % n];
            if (nums[i] > next) {
                drops++;
            }
        }

        return drops <= 1;
    }
}
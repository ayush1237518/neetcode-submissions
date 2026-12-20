class Solution {
    public boolean isMonotonic(int[] nums) {
        int n = nums.length;
        boolean increase = true;
        boolean decrease = true;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i] > nums[j]){
                    increase = false;
                }else if(nums[i] < nums[j]){
                    decrease = false;
                }
            }
        }
        return increase || decrease;
    }
}
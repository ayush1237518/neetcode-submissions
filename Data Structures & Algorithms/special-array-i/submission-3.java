class Solution {
    public boolean isArraySpecial(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<i+2 && j<n;j++){
                if(nums[i] % 2 == nums[j] % 2){
                    return false;
                }
            }
        }
        return true;
    }
}
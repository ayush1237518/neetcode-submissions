class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int left = 0;
        int sum1 = 0;
        for(int i=0;i<n;i++){
            while(left < i){
                sum1 += nums[left];
                left++;
            }
        int right = i+1;
        int sum2 = 0;
        while(right < n){
            sum2 += nums[right];
            right++;
        }
        if(sum1 == sum2){
            return i;
            }
        }
        return -1;
    }
}
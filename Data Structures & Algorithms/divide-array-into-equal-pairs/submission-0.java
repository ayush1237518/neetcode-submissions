class Solution {
    public boolean divideArray(int[] nums) {
        int n = nums.length / 2;
        int []freq = new int[501];
        for(int i=0;i<2*n;i++){
            freq[nums[i]]++;
        }
        for(int i=0;i<2*n;i++){
            if(freq[nums[i]] % 2 != 0){
                return false;
            }
        }
        return true;
    }
}
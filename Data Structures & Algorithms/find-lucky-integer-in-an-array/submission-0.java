class Solution {
    public int findLucky(int[] arr) {
        int n = arr.length;
        int max = -1;
        int []freq = new int[501];
        for(int i=0;i<n;i++){
            freq[arr[i]]++;
        }
        for(int i=0;i<n;i++){
            if(freq[arr[i]] == arr[i]){
                max = Math.max(max, arr[i]);
            }
        }
        return max;
    }
}
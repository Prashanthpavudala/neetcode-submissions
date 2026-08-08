class Solution {
    //brute force O(n^2)
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int result = 0;
        for(int i=0; i<n; i++){
            int count = 0;
            for(int j=i; j<n; j++){
                if(nums[j]==1){
                    count++;
                }else{
                    break;
                }
            }
            result = Math.max(result, count);
        }
        return result;
    }
}
class Solution {
    public boolean hasDuplicate(int[] nums) {
        /* 
        // brute force
        int n = nums.length;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
        */

        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        return nums.length != set.size() ? true : false;
    }
}
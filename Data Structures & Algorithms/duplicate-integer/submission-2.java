class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        for(int i = 0;i<n;i++){
            int j = nums[i];
            for(int k = i + 1;k<n;k++){
                if(j==nums[k]) return true;
            }
        }
        return false;
    }
}
class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean result = false;
        aa: for (int j = 0; j < nums.length; j++ ) {
            bb: for (int i = j+1; i < nums.length; i++) {
                if(nums[j] == nums[i]) {
                    result = true;
                    break aa;
                }
            }
        }
        return result;
    }
}

